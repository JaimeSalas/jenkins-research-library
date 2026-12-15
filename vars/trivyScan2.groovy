import com.example.Scanner 

def call(Map config = [:]) {
    def scanner = new Scanner(this, config.trivyImage ?: 'aquasec/trivy:latest')
    scanner.scanImage(
        config.target,
        config.configResource ?: 'trivy-config.yaml'
    )
}