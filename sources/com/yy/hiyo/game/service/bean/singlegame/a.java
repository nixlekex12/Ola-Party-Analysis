package com.yy.hiyo.game.service.bean.singlegame;

import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.j;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends j {
    private boolean a;

    /* JADX INFO: renamed from: com.yy.hiyo.game.service.bean.singlegame.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C1869a {
    }

    public static class b {
        private final GameContextDef$JoinFrom a;
        private boolean b;
        private String c;

        public b(GameContextDef$JoinFrom r1) {
            this.a = r1;
        }

        static /* synthetic */ GameContextDef$JoinFrom a(b r0) {
            return r0.a;
        }

        static /* synthetic */ boolean b(b r0) {
            return r0.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.c;
        }

        public a d() {
            return new a(this, null);
        }

        public b e(String r1) {
            this.c = r1;
            return this;
        }
    }

    private a(b r2) {
        super(b.a(r2));
        this.mFrom = b.a(r2);
        this.a = b.b(r2);
        this.playerSessionId = b.c(r2);
    }

    /* synthetic */ a(b r1, C1869a r2) {
        this(r1);
    }

    @Override // com.yy.hiyo.game.service.bean.j
    public String getPlayerSessionId() {
        return this.playerSessionId;
    }
}
