
pipeline {
    agent {
        label 'windows'
    }

    tools {
        jdk 'JDK-17'
        maven 'Maven-3.9'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Start API') {
            steps {
                echo 'Starting API with Docker Compose'

                powershell '''
                    docker compose down
                    if ($LASTEXITCODE -ne 0) {
                        throw "Docker Compose down failed"
                    }

                    docker compose up -d
                    if ($LASTEXITCODE -ne 0) {
                        throw "Docker Compose up failed"
                    }
                '''
            }
        }

        stage('Wait for API') {
            steps {
                echo 'Waiting for API to become available'

                powershell '''
                    $maxAttempts = 30
                    $attempt = 0
                    $apiReady = $false

                    while ($attempt -lt $maxAttempts -and -not $apiReady) {
                        try {
                            $response = Invoke-WebRequest `
                                -Uri "http://localhost:3000/posts" `
                                -TimeoutSec 2

                            if ($response.StatusCode -eq 200) {
                                $apiReady = $true
                            }
                        }
                        catch {
                            Start-Sleep -Seconds 2
                        }

                        $attempt++
                    }

                    if (-not $apiReady) {
                        throw "API did not become ready in time"
                    }

                    Write-Host "API is ready"
                '''
            }
        }

        stage('Run Tests') {
            steps {
                echo 'Running Maven tests'
                powershell 'mvn clean test'
            }

            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
    }

    post {
        always {
            echo 'Stopping API'

            powershell '''
                docker compose down
                if ($LASTEXITCODE -ne 0) {
                    Write-Warning "Docker Compose cleanup failed"
                }
            '''
        }
    }
}
