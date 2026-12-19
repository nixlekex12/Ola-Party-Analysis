package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class WorldFightingData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final Map<String, String> blueTeamBarrages;

    @NotNull
    private String currentBarrage;

    @NotNull
    private String gid;

    @NotNull
    private final com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.a playInfo;

    @NotNull
    private final Map<String, String> redTeamBarrages;

    @KvoFieldAnnotation(name = "sendAcceptInviteEvent")
    @Nullable
    private c sendAcceptInviteEvent;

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

    public WorldFightingData() {
        this.gid = "";
        this.playInfo = new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.a();
        this.currentBarrage = "666";
        this.redTeamBarrages = new LinkedHashMap();
        this.blueTeamBarrages = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> getBlueTeamBarrages() {
        return this.blueTeamBarrages;
    }

    @NotNull
    public final String getCurrentBarrage() {
        return this.currentBarrage;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.a getPlayInfo() {
        return this.playInfo;
    }

    @NotNull
    public final Map<String, String> getRedTeamBarrages() {
        return this.redTeamBarrages;
    }

    @Nullable
    public final c getSendAcceptInviteEvent() {
        return this.sendAcceptInviteEvent;
    }

    public final void setCurrentBarrage(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.currentBarrage = r2;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setSendAcceptInviteEvent(@Nullable c r2) {
        setValue("sendAcceptInviteEvent", r2);
    }
}
