
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Verify Environment') {
            steps {
                sh '''
                    export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
                    export PATH=$JAVA_HOME/bin:/usr/share/maven/bin:$PATH

                    java -version
                    mvn -version
                '''
            }
        }
        
        stage('LoginPage Tests') {
            steps {
                sh '''
                    export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
                    export PATH=$JAVA_HOME/bin:/usr/share/maven/bin:$PATH

                    mvn clean test -Dtest=LoginTest
                '''
            }
        }

        stage('HomePage Tests') {
            steps {
                sh '''
                    export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
                    export PATH=$JAVA_HOME/bin:/usr/share/maven/bin:$PATH

                    mvn clean test -Dtest=HomePageTest
                '''
            }
        }

        stage('ContactUs Tests') {
            steps {
                sh '''
                    export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
                    export PATH=$JAVA_HOME/bin:/usr/share/maven/bin:$PATH

                    mvn test -Dtest=ContactUsTest
                '''
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: true

            archiveArtifacts artifacts: 'target/surefire-reports/**',
                             allowEmptyArchive: true
        }
    }
}

