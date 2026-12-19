package com.yy.hiyo.gamelist.base.service.mygame;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class MyGameModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "myGames")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b> myGames;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public MyGameModuleData() {
        this.myGames = new com.yy.base.event.kvo.list.a(this, "myGames");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getMyGames() {
        return this.myGames;
    }
}
