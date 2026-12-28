# The project app

`docker buildx build -t the_project .`

`k3d image import the_project`

`kubectl apply -f manifests/deployment.yaml`

`kubectl apply -f manifests/service.yaml`
