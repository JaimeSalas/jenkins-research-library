def call(Map config = [:]) {
    def target = config.target ?: '.'
    def severity = config.severity ?: 'HIGH,CRITICAL'
    def failBuild = config.failBuild != null ? config.failBuild : true
    def exitCode = failBuild ? '1' : '0'

    echo "Running Trivy scan on ${target} (severity: ${severity})"
    sh "trivy image --severity ${severity} --exit-code ${exitCode} ${target}"
}

/*
steps {
                dir("${WORKSPACE}/solution") {
                    // Trivy connects to DinD over DOCKER_HOST to scan the built image
                    sh 'trivy image --severity HIGH,CRITICAL --format json -o docker-image-report.json ${FULL_IMAGE} || true'
                    // sh 'trivy image --severity HIGH,CRITICAL --exit-code 1 ${FULL_IMAGE}'
                    catchError(buildResult: 'UNSTABLE', stageResult: 'UNSTABLE') {
                        sh 'trivy image --severity HIGH,CRITICAL --exit-code 1 ${FULL_IMAGE}'
                    }
                }
            }
*/