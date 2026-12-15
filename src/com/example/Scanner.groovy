package com.example

class Scanner implements Serializable {
    private final def steps 
    private final String trivyImage
    private final String dindArgs

    Scanner(def steps, String trivyImage = 'aquasec/trivy:latest') {
        this.steps = steps 
        this.trivyImage = trivyImage
        this.dindArgs = "--entrypoint=\"\" --network=host -u root -v /var/run/docker.sock:/var/run/docker.sock"
    }

    void scanImage(String target, String configResource = 'trivy-config.yaml') {
        if (!target) {
            steps.error('Scanner.scanImage: "target" image name is required.')
        }

        // Load YAML from resources/ and write it into the current workspace
        String configContent = steps.libraryResource(configResource)
        steps.writeFile(file: 'trivy.yaml', text: configContent)

        steps.docker.image(this.trivyImage).inside(this.dindArgs) {
            steps.echo "Scanning ${target} using ${configResource}..."
            steps.sh "trivy image --config trivy.yaml ${target}"
        }
    }
}