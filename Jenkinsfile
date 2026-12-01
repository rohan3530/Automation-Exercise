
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

                    mkdir -p target/testng-reports
                    cp target/surefire-reports/testng-results.xml target/testng-reports/LoginTest.xml
                '''
            }
        }

        stage('HomePage Tests') {
            steps {
                sh '''
                    export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
                    export PATH=$JAVA_HOME/bin:/usr/share/maven/bin:$PATH

                    mvn test -Dtest=HomePageTest

                    cp target/surefire-reports/testng-results.xml target/testng-reports/HomePageTest.xml
                '''
            }
        }

        stage('ContactUs Tests') {
            steps {
                sh '''
                    export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
                    export PATH=$JAVA_HOME/bin:/usr/share/maven/bin:$PATH

                    mvn test -Dtest=ContactUsTest

                    cp target/surefire-reports/testng-results.xml target/testng-reports/ContactUsTest.xml
                '''
            }
        }
    }

    post {
        always {
            testNG(
                reportFilenamePattern: 'target/testng-reports/*.xml'
            )

            junit testResults: 'target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: true

            archiveArtifacts artifacts: 'target/surefire-reports/**,target/testng-reports/**',
                             allowEmptyArchive: true
        }
    }
}

