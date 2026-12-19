package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class HiidoGroupEvent {

    @NotNull
    private Map<String, String> cilentDimens;

    @NotNull
    private Map<String, String> dimens;

    @NotNull
    private String eventName;

    @NotNull
    private String eventSubName;

    @NotNull
    private Map<String, String> extras;

    @NotNull
    private String sessionId;

    @NotNull
    private List<EventValue> values;

    @DontProguardClass
    public static final class EventValue {

        @NotNull
        private String calAction;

        @NotNull
        private String key;

        @NotNull
        private Number value;

        public EventValue() {
            this.key = "";
            this.value = 0;
            this.calAction = "";
        }

        @NotNull
        public final String getCalAction() {
            return this.calAction;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @NotNull
        public final Number getValue() {
            return this.value;
        }

        public final void setCalAction(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.calAction = r2;
        }

        public final void setKey(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.key = r2;
        }

        public final void setValue(@NotNull Number r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.value = r2;
        }
    }

    public HiidoGroupEvent() {
        this.sessionId = "";
        this.eventName = "";
        this.eventSubName = "";
        this.cilentDimens = new LinkedHashMap();
        this.dimens = new LinkedHashMap();
        this.extras = new LinkedHashMap();
        this.values = new ArrayList();
    }

    @NotNull
    public final Map<String, String> getCilentDimens() {
        return this.cilentDimens;
    }

    @NotNull
    public final Map<String, String> getDimens() {
        return this.dimens;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final String getEventSubName() {
        return this.eventSubName;
    }

    @NotNull
    public final Map<String, String> getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final List<EventValue> getValues() {
        return this.values;
    }

    public final void setCilentDimens(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cilentDimens = r2;
    }

    public final void setDimens(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.dimens = r2;
    }

    public final void setEventName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.eventName = r2;
    }

    public final void setEventSubName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.eventSubName = r2;
    }

    public final void setExtras(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extras = r2;
    }

    public final void setSessionId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sessionId = r2;
    }

    public final void setValues(@NotNull List<EventValue> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.values = r2;
    }
}
