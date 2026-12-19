package com.yy.im.cim;

import android.util.Log;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class f extends CIMProxy.h {
    private JSONObject c;

    class a implements CIMProxy.d {
        a() {
        }

        @Override // com.yy.im.cim.CIMProxy.d
        public CIMProxy.h a(byte[] r5) {
            Log.i("MsgItem", "makeChatContent");
            return new f(com.yy.base.utils.json.a.f(new String(r5)));
        L5:
            th = move-exception;
            Log.i("MsgItem", "create MsgItem: Failed parsing - " + th.getMessage(), th);
            com.yy.base.logger.m.c("MsgItem", "create MsgItem: Failed parsing - " + th.getMessage(), th, new Object[0]);
            return null;
        }

        @Override // com.yy.im.cim.CIMProxy.d
        public byte[] b(CIMProxy.h r4) {
            return f.c((f) r4).toString().getBytes();
        L4:
            e = move-exception;
            com.yy.base.logger.m.c("MsgItem", "parse MsgItem: Failed parsing - " + e.getMessage(), e, new Object[0]);
            return null;
        }

        public String toString() {
            return "CIMMsgItem";
        }

        @Override // com.yy.im.cim.CIMProxy.d
        public int type() {
            return HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        }
    }

    public f() {
    }

    public f(long r3, long r5, String r7) {
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        this.c = r0;     // Catch: JSONException -> L5
        r0.put("pushid", r3);     // Catch: JSONException -> L5
        this.c.put("innertype", r5);     // Catch: JSONException -> L5
        this.c.put(RemoteMessageConst.MessageBody.MSG, r7);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("MsgItem", e);
        e.printStackTrace();
    }

    public f(JSONObject r1) {
        this.c = r1;
    }

    static /* synthetic */ JSONObject c(f r0) {
        return r0.c;
    }

    public static void g() {
        a r0 = new a();
        com.yy.base.logger.m.l("MsgItem", "register codecs: " + r0 + "for type: " + r0.type(), new Object[0]);
        CIMProxy.h.b(r0);
    }

    @Override // kmm.com.hummer.im.model.chat.b
    public int a() {
        return HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
    }

    public long d() {
        return this.c.getLong("innertype");
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("MsgItem", "ex:" + e.getMessage(), e, new Object[0]);
        return 0;
    }

    public String e() {
        return this.c.getString(RemoteMessageConst.MessageBody.MSG);
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("MsgItem", "ex:" + e.getMessage(), e, new Object[0]);
        return "";
    }

    public long f() {
        return Long.parseLong(this.c.optString("pushid", "0"));
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("MsgItem", e);
        return 0;
    }

    public String toString() {
        return "HagoMsgItem:" + this.c;
    }
}
