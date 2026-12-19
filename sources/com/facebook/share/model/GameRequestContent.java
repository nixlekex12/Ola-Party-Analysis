package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class GameRequestContent implements ShareModel {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<GameRequestContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final ActionType actionType;

    @Nullable
    private final String cta;

    @Nullable
    private final String data;

    @Nullable
    private final Filters filters;

    @Nullable
    private final String message;

    @Nullable
    private final String objectId;

    @Nullable
    private final List<String> recipients;

    @Nullable
    private final List<String> suggestions;

    @Nullable
    private final String title;

    @Metadata
    public static final enum ActionType extends Enum<ActionType> {
        private static final /* synthetic */ ActionType[] $VALUES = null;
        public static final ActionType ASKFOR = null;
        public static final ActionType INVITE = null;
        public static final ActionType SEND = null;
        public static final ActionType TURN = null;

        private static final /* synthetic */ ActionType[] $values() {
            return new ActionType[]{SEND, ASKFOR, TURN, INVITE};
        }

        static {
            SEND = new ActionType("SEND", 0);
            ASKFOR = new ActionType("ASKFOR", 1);
            TURN = new ActionType("TURN", 2);
            INVITE = new ActionType("INVITE", 3);
            $VALUES = $values();
        }

        private ActionType(String r1, int r2) {
            super(r1, r2);
        }

        public static ActionType valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (ActionType) Enum.valueOf(ActionType.class, r1);
        }

        public static ActionType[] values() {
            ActionType[] r0 = $VALUES;
            return (ActionType[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final enum Filters extends Enum<Filters> {
        private static final /* synthetic */ Filters[] $VALUES = null;
        public static final Filters APP_NON_USERS = null;
        public static final Filters APP_USERS = null;
        public static final Filters EVERYBODY = null;

        private static final /* synthetic */ Filters[] $values() {
            return new Filters[]{APP_USERS, APP_NON_USERS, EVERYBODY};
        }

        static {
            APP_USERS = new Filters("APP_USERS", 0);
            APP_NON_USERS = new Filters("APP_NON_USERS", 1);
            EVERYBODY = new Filters("EVERYBODY", 2);
            $VALUES = $values();
        }

        private Filters(String r1, int r2) {
            super(r1, r2);
        }

        public static Filters valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (Filters) Enum.valueOf(Filters.class, r1);
        }

        public static Filters[] values() {
            Filters[] r0 = $VALUES;
            return (Filters[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a {
    }

    @Metadata
    public static final class b implements Parcelable.Creator<GameRequestContent> {
        b() {
        }

        @NotNull
        public GameRequestContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new GameRequestContent(r2);
        }

        @NotNull
        public GameRequestContent[] b(int r1) {
            return new GameRequestContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GameRequestContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GameRequestContent[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new c(null);
        CREATOR = new b();
    }

    public GameRequestContent(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        this.message = r2.readString();
        this.cta = r2.readString();
        this.recipients = r2.createStringArrayList();
        this.title = r2.readString();
        this.data = r2.readString();
        this.actionType = (ActionType) r2.readSerializable();
        this.objectId = r2.readString();
        this.filters = (Filters) r2.readSerializable();
        this.suggestions = r2.createStringArrayList();
    }

    private GameRequestContent(a r1) {
        throw null;
    }

    public /* synthetic */ GameRequestContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final ActionType getActionType() {
        return this.actionType;
    }

    @Nullable
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    public final String getData() {
        return this.data;
    }

    @Nullable
    public final Filters getFilters() {
        return this.filters;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getObjectId() {
        return this.objectId;
    }

    @Nullable
    public final List<String> getRecipients() {
        return this.recipients;
    }

    @Nullable
    public final List<String> getSuggestions() {
        return this.suggestions;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Deprecated
    @Nullable
    public final String getTo() {
        List<String> r0 = this.recipients;
        if (r0 != null) goto L7;
        return null;
    L7:
        return TextUtils.join(",", r0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "out");
        r1.writeString(this.message);
        r1.writeString(this.cta);
        r1.writeStringList(this.recipients);
        r1.writeString(this.title);
        r1.writeString(this.data);
        r1.writeSerializable(this.actionType);
        r1.writeString(this.objectId);
        r1.writeSerializable(this.filters);
        r1.writeStringList(this.suggestions);
    }
}
