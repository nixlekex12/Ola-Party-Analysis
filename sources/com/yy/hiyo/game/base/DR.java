package com.yy.hiyo.game.base;

import com.yy.hiyo.dyres.inner.c;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class DR implements n {
    private static volatile List<d> allRes;
    public static final d bg_game_coins_result = null;
    public static final d bg_game_coins_result_land = null;
    public static final d download_bubble = null;
    public static final d icon_dezhoupoker_logo = null;
    private static final Object sLock = null;

    static {
        bg_game_coins_result = new d("game-base", "bg_game_coins_result.png", "646628397fa2f2d955d0efe7fe50f527", "https://o-static.ihago.net/ctest/646628397fa2f2d955d0efe7fe50f527/bg_game_coins_result.png", 0, 0);
        bg_game_coins_result_land = new d("game-base", "bg_game_coins_result_land.png", "6bcd2b787c655a926019054b050360ac", "https://o-static.ihago.net/ctest/6bcd2b787c655a926019054b050360ac/bg_game_coins_result_land.png", 0, 0);
        download_bubble = new d("game-base", "download_bubble.svga", "f1dc4fb18b4131a89b8ce3265a221a11", "https://o-static.ihago.net/ctest/f1dc4fb18b4131a89b8ce3265a221a11/download_bubble.svga", 1, 0);
        icon_dezhoupoker_logo = new d("game-base", "icon_dezhoupoker_logo.png", "8bc5bde358df90be370dd4baf17cb2ef", "https://o-static.ihago.net/cdyres/8bc5bde358df90be370dd4baf17cb2ef/icon_dezhoupoker_logo.png", 0, 0);
        sLock = new Object();
        c.a.b(new DR());
    }

    private DR() {
    }

    public static final void init() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<d> getAllRes() {
        if (allRes != null) goto L15;
        Object r0 = sLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (allRes != null) goto L9;
        List r1 = Arrays.asList(new d[]{bg_game_coins_result, bg_game_coins_result_land, download_bubble, icon_dezhoupoker_logo});     // Catch: Throwable -> L11
        Collections.sort(r1, new AnonymousClass1(this));     // Catch: Throwable -> L11
        allRes = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return allRes;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "game-base";
    }
}
