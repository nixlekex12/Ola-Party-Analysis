package com.yy.videoplayer.render;

/* JADX INFO: loaded from: classes10.dex */
public class YMFProgramNV21 extends YMFProgramBase {
    public YMFProgramNV21() {
        super("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", "precision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D tex_y;\nuniform sampler2D tex_uv;\nvoid main (void) {\n    vec3 yuv;\n    yuv.x = texture2D(tex_y, vTextureCoord).r;\n    yuv.y = texture2D(tex_uv, vTextureCoord).a - 0.5;\n    yuv.z = texture2D(tex_uv, vTextureCoord).r - 0.5;\n    yuv.x = 1.1643 * yuv.x - 0.0728;\n    vec3 rgb = vec3(\n        yuv.x + 1.5958 * yuv.z,        yuv.x - 0.39173 * yuv.y - 0.8129 * yuv.z,        yuv.x + 2.017 * yuv.y    );\n    gl_FragColor = vec4(rgb, 1);\n}");
    }

    @Override // com.yy.videoplayer.render.IProgram
    public void enableWaterMarker(boolean r1) {
    }

    @Override // com.yy.videoplayer.render.YMFProgramBase
    protected void onSetAttributeValue() {
        setVertexAttribPointer("aPosition", 2, 5126, false, getVertexCoordStride(), getVertexCoordData());
        setVertexAttribPointer("aTextureCoord", 2, 5126, false, getTextureCoordStride(), getTextureCoordData());
    }

    @Override // com.yy.videoplayer.render.YMFProgramBase
    protected void onSetUniformValue() {
        setUniformMatrix4fv("uMVPMatrix", 1, false, getVertexMatrix(), 0);
        setUniformMatrix4fv("uTexMatrix", 1, false, getTextureMatrix(), 0);
        setUniform1i("tex_y", 0);
        setUniform1i("tex_uv", 1);
    }

    @Override // com.yy.videoplayer.render.YMFProgramBase
    protected void onUnSetAttributeValue() {
        unSetVertexAttribPointer("aPosition");
        unSetVertexAttribPointer("aTextureCoord");
    }

    @Override // com.yy.videoplayer.render.IProgram
    public int programType() {
        return 1;
    }
}
