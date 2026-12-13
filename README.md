This poryect show three differents solids, a cube, a cone, and a torus, each of them has a curve with them, the cube has a coons curve, the cone has a Ferguson, 
and the torus a Bezier curve, this curves move with the object has it changes. Also there is a parametrix curve in the center, a butterfly curve.

The possible changes in the objects are to move around the view, it can be bigger, or smaller, or rotate around one of the edges, also the changes can be totaly
erased, or erase the last one. Also the changes can be done in a local or in a global space.

The objects can be select, so you choose which object will move, if it is not selected it would be the torus the object that will change.

Also there is the camera that can be move with WASD, or with QE to rotate to the left or to the right, SHIFT to go up, CTRL to go down, also it can be changed the 
projection with O to ortographic or to P to perspective.

All this is done with the changes in the pipeline, so it follows the model transformation, the view, the projection, the clipping, the pass to normalice coordinates,
the proyection in the plane XY, in the resolution of our window, the rasterization, and the pixel colorization.
