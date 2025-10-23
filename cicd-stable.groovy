node('linux') {
  stage ('Poll') {
    checkout([
      $class: 'GitSCM', branches: [[name: '*/main']], extensions: [],
      userRemoteConfigs: [[url: 'https://github.com/zopencommunity/xtransport.git']]])
  }
  stage('Build') {
    build job: 'Port-Pipeline', parameters: [
      string(name: 'PORT_GITHUB_REPO', value: 'https://github.com/zopencommunity/xtransport.git'),
      string(name: 'PORT_DESCRIPTION', value: 'Xtrans is a library of code that is shared among X client and server implementations.'),
      string(name: 'BUILD_LINE', value: 'STABLE')
    ]
  }
}
