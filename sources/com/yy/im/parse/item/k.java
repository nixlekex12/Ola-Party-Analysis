package com.yy.im.parse.item;

import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.yy.appbase.im.GameMessageModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class k extends com.yy.im.parse.a {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hiyo.im.base.o d;
        final /* synthetic */ k f;

        a(k r1, String r2, String r3, String r4, com.yy.hiyo.im.base.o r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("IImMsgParse", "接收到游戏版本不兼容消息", new Object[0]);
            GameMessageModel r0 = new GameMessageModel();
            r0.setGameName(this.a);
            r0.setGameId(this.b);
            r0.setPkId(this.c);
            r0.setFromUserId(this.d.b());
            Message r1 = Message.obtain();
            r1.what = com.yy.im.msg.a.I;
            r1.obj = r0;
            com.yy.framework.core.v.r().n(r1);
        }
    }

    public k() {
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r9) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r9);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.base.taskexecutor.u.W(new a(this, r2.optString("gameName"), r2.optString("gameId"), r2.optString("pkId"), r9));
        return null;
    }
}
