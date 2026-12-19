package com.ycloud.gpuimagefilter.param;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class q extends c {
    public String a;
    public int b;

    public q() {
        this.b = -1;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r3) {
        super.assign(r3);
        q r4 = (q) r3;
        this.b = r4.b;
        this.a = r4.a;
        com.ycloud.toolbox.log.c.j(this, "PuzzleFilterParameter assgine, mStartPtsMs:" + this.mStartPtsMs + ",mLastPtsMs:" + this.mLastPtsMs + ",mPuzzleDirectory" + this.a);
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: JSONException -> L4
        r3.put("key_param_ondex", this.b);     // Catch: JSONException -> L4
        r3.put("key_param_puzzle_dir", this.a);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PuzzleFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r2) throws JSONException {
        super.unmarshall(r2);
        this.b = r2.getInt("key_param_ondex");
        this.a = r2.getString("key_param_puzzle_dir");
    }
}
