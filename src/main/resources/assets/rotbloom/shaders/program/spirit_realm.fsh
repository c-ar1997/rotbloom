#version 150

uniform sampler2D InputColor;
uniform float Time;
uniform vec2 InSize;
in vec2 texCoord;

out vec4 fragColor;

float intensity(in vec4 color){
    return sqrt((color.x*color.x)+(color.y*color.y)+(color.z*color.z));
}

vec3 sobel(float stepx, float stepy, vec2 center){
    // get samples around pixel
    float tleft = clamp(intensity(texture(InputColor,center + vec2(-stepx,stepy))), 0.25, 0.99);
    float left = clamp(intensity(texture(InputColor,center + vec2(-stepx,0))), 0.25, 0.99);
    float bleft = clamp(intensity(texture(InputColor,center + vec2(-stepx,-stepy))), 0.25, 0.99);
    float top = clamp(intensity(texture(InputColor,center + vec2(0,stepy))), 0.25, 0.99);
    float bottom = clamp(intensity(texture(InputColor,center + vec2(0,-stepy))), 0.25, 0.99);
    float tright = clamp(intensity(texture(InputColor,center + vec2(stepx,stepy))), 0.25, 0.99);
    float right = clamp(intensity(texture(InputColor,center + vec2(stepx,0))), 0.25, 0.99);
    float bright = clamp(intensity(texture(InputColor,center + vec2(stepx,-stepy))),0.25,0.99);

    // Sobel masks (see http://en.wikipedia.org/wiki/Sobel_operator)
    //        1 0 -1     -1 -2 -1
    //    X = 2 0 -2  Y = 0  0  0
    //        1 0 -1      1  2  1

    // You could also use Scharr operator:
    //        3 0 -3        3 10   3
    //    X = 10 0 -10  Y = 0  0   0
    //        3 0 -3        -3 -10 -3

    float x1 = tleft + 0.01*left + bleft - tright - 0.01*right - bright;
    float y1 = -tleft - 0.01*top - tright + bleft + 0.01* bottom + bright;
    float x = clamp(x1,0.05,1.95);
    float y = clamp(y1,0.05,1.95);
    float colorR = sqrt((x*x) + (x*x));
    float colorG = sqrt((y*y) + (y*y));
    float colorB = sqrt((x*x) + (x*x));
    return vec3(colorR / 1.5 ,colorG / 1.2,colorB * 1.2) * 1.;
}

void main() {
    fragColor = texture(InputColor,texCoord);
    vec2 uv = texCoord;
    float step = sin(Time*2.0) + 4.;
    float factor = fract(step);
    step = floor(step);
    step *= 1.1;

    vec3 col = texture(InputColor, uv).rgb;

    fragColor = vec4(sobel(step/InSize.x, step/InSize.y, uv),1.0);
}