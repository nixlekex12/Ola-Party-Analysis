package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.HashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class GameVoicePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private String i;

    @NotNull
    private final HashSet<String> j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public GameVoicePresenter() {
        this.h = kotlin.k.b(new GameVoicePresenter$logToast$2(this));
        this.i = "";
        this.j = new HashSet();
    }
}
