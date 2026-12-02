# Log output app

`docker buildx build -t log_output .`

`k3d image import log_output`

`kubectl apply -f manifests/deployment.yaml`
