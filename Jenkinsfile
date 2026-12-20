
pipeline {
    agent any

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
                echo 'Starting API'
                powershell 'docker compose up -d'
                sleep time: 5, unit: 'SECONDS'
            }
        }

        stage('Run Tests') {
            steps {
                echo 'Running API tests'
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
            powershell 'docker compose down'
        }
    }
}
