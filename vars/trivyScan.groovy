def call(Map config = [:]) {
    def target = config.target ?: '.'
    def severity = config.severity ?: 'HIGH,CRITICAL'
    def failBuild = config.failBuild != null ? config.failBuild : true
    def exitCode = failBuild ? '1' : '0'

    echo "Running Trivy scan on ${target} (severity: ${severity})"
    sh "trivy image --severity ${severity} --exit-code ${exitCode} ${target}"
}