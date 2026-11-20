pipeline {
    agent any
    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
        disableConcurrentBuilds()
    }
    tools {
        jdk 'jdk21'
        maven 'maven3'
    }
    triggers {
        pollSCM('H/2 * * * *')
    }
    stages {
        stage('Fix Git Ownership') {
            steps {
                bat 'git config --global --add safe.directory C:/repos/StringCalculatorDemo.git'
            }
        }
        stage('Checkout') {
            steps {
                checkout([$class: 'GitSCM',
                          branches: [[name: '*/main']],
                          userRemoteConfigs: [[url: 'file:///C:/repos/StringCalculatorDemo.git']]])
            }
        }
        stage('Build & Test') {
            steps {
                bat 'mvn clean test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                    publishHTML([allowMissing: true,
                                 alwaysLinkToLastBuild: true,
                                 keepAll: true,
                                 reportDir: 'target/site/jacoco',
                                 reportFiles: 'index.html',
                                 reportName: 'JaCoCo Report'])
                }
            }
        }
        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }
        stage('Deploy Local Production') {
            steps {
                echo "Запуск исполняемого артефакта в продакшн-окружении..."
                bat 'start /B java -jar target/StringCalculatorDemo-1.0.0.jar > production_app.log 2>&1'
            }
        }
    }
}