#version 150

uniform sampler2D InputColor;
uniform float Time;
uniform vec2 InSize;
in vec2 texCoord;

out vec4 fragColor;

void main() {
    fragColor = texture(InputColor,texCoord);
    vec2 uv = texCoord;

    float step = sin(Time*2.5 + uv.y * 22.5) + 2.5;
    float factor = fract(step);
    step = floor(step);
    step *= 1.1;

    vec3 texel = vec3(1. / InSize, 0);
    float up1 = length(texture(InputColor, uv + (step * texel.zy)).xyz);
    float right1 = length(texture(InputColor, uv + (step * texel.xz)).xyz);
    float up2 = length(texture(InputColor, uv + ((step + 1.) * texel.zy)).xyz);
    float right2 = length(texture(InputColor, uv + ((step + 1.) * texel.xz)).xyz);

    float down1 = length(texture(InputColor, uv - (step * texel.zy)).xyz);
    float left1 = length(texture(InputColor, uv - (step * texel.xz)).xyz);
    float down2 = length(texture(InputColor, uv - ((step + 1.) * texel.zy)).xyz);
    float left2 = length(texture(InputColor, uv - ((step + 1.) * texel.xz)).xyz);

    float up = length(mix(up1, up2, factor));
    float right = length(mix(right1, right2, factor));

    float down = length(mix(down1, down2, factor));
    float left = length(mix(left1, left2, factor));

    vec3 colG = texture(InputColor,uv).xyz;
    vec3 colP = texture(InputColor,uv).xyz;
    colG = max(abs(colG - up), abs(colG - right));
    colP = max(abs(colP - down), abs(colP - left));

    float error = up + right - down - left;
    float darker = 0.15;

    fragColor = vec4((error - darker) / 1.8,(-error - darker) * 1.2, (error - darker) / 1.2,1.0) * 1.2;

}