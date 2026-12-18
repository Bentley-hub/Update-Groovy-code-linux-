pipeline {
    agent { label 'built-in' }
    triggers { cron('H 3 * * 0') }
    options { disableConcurrentBuilds() }
    environment { DEBIAN_FRONTEND = 'noninteractive' }
    stages {
        stage('Update') {
            steps { sh 'sudo -n apt-get update' }
        }
        stage('Upgrade') {
            steps { sh 'sudo -n apt-get upgrade -y -o Dpkg::Options::=--force-confold' }
        }
        stage('Clean') {
            steps {
                sh 'sudo -n apt-get autoremove -y'
                sh 'sudo -n apt-get clean'
            }
        }
    }
}
