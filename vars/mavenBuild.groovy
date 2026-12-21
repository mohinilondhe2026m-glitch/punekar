
def call() {
	stage('deploy using Shared Library') {
	    echo "running maven deploy from shared Library..."
	    sh 'mvn deploy'
	}
}
