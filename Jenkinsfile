
pipeline {
    agent any

    tools {
        maven 'maven'
    }

    stages {

        stage("Deploy to Dev") {
            steps {
                echo("Deploy to Dev")
            }
        }

        stage('Sanity API Automation Test on DEV') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    dir('dev-api-tests') {
                        git 'https://github.com/BikramChatterjee9/ApiProject4.git'

                        sh "mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/xmls/testng_regression.xml"
                    }
                }
            }
        }

        stage("Deploy to QA") {
            steps {
                echo("Deploy to QA done")
            }
        }

        stage('Regression API Automation Tests on QA') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    dir('qa-api-tests') {
                        git 'https://github.com/naveenanimation20/Jan2025APIFramework.git'

                        sh "mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/xmls/testng_regression.xml"
                    }
                }
            }
        }

        stage("Deploy to Stage") {
            steps {
                echo("Deploy to Stage")
            }
        }

        stage('Sanity API Automation Test on Stage') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    dir('stage-api-tests') {
                        git 'https://github.com/naveenanimation20/Jan2025APIFramework.git'

                        sh "mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/xmls/testng_regression.xml"
                    }
                }
            }
        }

        stage("Deploy to PROD") {
            steps {
                echo("Deploy to PROD")
            }
        }

        stage('Sanity API Automation Test on PROD') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    dir('prod-api-tests') {
                        git 'https://github.com/naveenanimation20/Jan2025APIFramework.git'

                        sh "mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/xmls/testng_regression.xml"
                    }
                }
            }
        }
    }
}
