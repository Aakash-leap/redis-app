pipeline {
  agent any
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Build')    { steps { sh 'mvn -B clean package' } }
    stage('Docker Build') {
      steps { sh 'docker build -t redis-app:${BUILD_NUMBER} -t redis-app:latest .' }
    }
    stage('Deploy') {
      steps {
        sh 'docker compose -f /opt/lab/docker-compose.yml up -d --no-deps --force-recreate app'
      }
    }
    stage('Smoke Test') {
      steps {
        sh 'sleep 15 && curl -fsS http://localhost:8082/api/hits'
      }
    }
  }
  post {
    success { echo 'Deployed' }
    failure { echo 'Pipeline failed' }
  }
}
