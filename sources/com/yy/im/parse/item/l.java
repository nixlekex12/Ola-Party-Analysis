package com.yy.im.parse.item;

import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.yy.appbase.im.GameMessageModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class l extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ l d;

        a(l r1, String r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            GameMessageModel r0 = new GameMessageModel();
            r0.setGameName(this.a);
            r0.setGameId(this.b);
            r0.setPkId(this.c);
            Message r1 = Message.obtain();
            r1.what = com.yy.im.msg.a.H;
            r1.obj = r0;
            com.yy.framework.core.v.r().n(r1);
        }
    }

    public l(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r7) {
        Pair<JSONObject, JSONObject> r1 = com.yy.hiyo.im.p.c(r7);
        JSONObject r2 = (JSONObject) r1.first;
        JSONObject r3 = (JSONObject) r1.second;
        String r4 = r3.optString("gameName");
        String r5 = r3.optString("gameId");
        String r6 = r3.optString("pkId");
        if (this.a.getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L5;
        ((com.yy.hiyo.game.service.j) this.a.getServiceManager().U(com.yy.hiyo.game.service.j.class)).ii(r7.b(), r5, r6);
    L5:
        com.yy.base.taskexecutor.u.W(new a(this, r4, r5, r6));
        return null;
    }
}
