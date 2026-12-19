package com.yy.hiyo.game.base.module.jscallappmodule;

import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface IComGameCallAppCallBack {

    public static final class DefaultImpls {
        public static long getId(@NotNull IComGameCallAppCallBack r2) {
            return 0;
        }

        public static /* synthetic */ void notifyGame$default(IComGameCallAppCallBack r0, Object r1, AppNotifyGameDefine r2, long r3, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 4) == 0) goto L6;
            r3 = 0;
        L6:
            r0.notifyGame(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyGame");
        }

        public static /* synthetic */ void notifyGameWithOutReg$default(IComGameCallAppCallBack r0, Object r1, AppNotifyGameDefine r2, long r3, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 4) == 0) goto L6;
            r3 = 0;
        L6:
            r0.notifyGameWithOutReg(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyGameWithOutReg");
        }
    }

    <T> void callGame(T r1);

    long getId();

    <T> void notifyGame(T r1, @NotNull AppNotifyGameDefine r2, long r3);

    <T> void notifyGameWithOutReg(T r1, @NotNull AppNotifyGameDefine r2, long r3);
}
