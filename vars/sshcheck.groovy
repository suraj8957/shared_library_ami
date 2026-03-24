def call(String ip) {
    
    def key = "/var/lib/jenkins/ot_micro_service.pem"
    def user = "ubuntu"

    sh "ssh -i ${key} -o StrictHostKeyChecking=no ${user}@${ip} 'echo connected'"
}
