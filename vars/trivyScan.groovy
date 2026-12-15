def call(Map config = [:]) {
    def target = config.target ?: '.'
    def severity = config.severity ?: 'HIGH,CRITICAL'
    def failBuild = config.failBuild != null ? config.failBuild : true
    def exitCode = failBuild ? '1' : '0'

    def reportFile = config.reportFile ?: 'trivy-report.json'
    def format = config.format ?: 'json'

    echo "Running Trivy scan on ${target} (severity: ${severity})"
    
    // sh "trivy image --severity ${severity} --exit-code ${exitCode} ${target}"
    try {
        sh "trivy image --severity ${severity} --format ${format} -o ${reportFile} --exit-code ${exitCode} ${target}"
    } finally {
        archiveArtifacts artifacts: reportFile, allowEmptyArchive: true
    }
}
