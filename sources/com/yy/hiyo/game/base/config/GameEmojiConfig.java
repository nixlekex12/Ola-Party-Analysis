package com.yy.hiyo.game.base.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.kvomodule.GameEmoji;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameEmojiConfig extends a {
    private List<GameEmoji> mEmojis;

    public GameEmojiConfig() {
        this.mEmojis = new ArrayList();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.GAME_EMOJIS;
    }

    public List<GameEmoji> getEmojis() {
        return this.mEmojis;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        this.mEmojis.clear();
        if (p1.E(r2) == true) goto L15;
        List r3 = com.yy.base.utils.json.a.i(r2, GameEmoji.class);     // Catch: Exception -> L10
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isEmpty() == true) goto L17;
        this.mEmojis.addAll(r3);     // Catch: Exception -> L10
        return;
    L17:
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
