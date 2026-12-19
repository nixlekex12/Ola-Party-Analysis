package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomInfoRes extends AndroidMessage<GetRoomInfoRes, Builder> {
    public static final ProtoAdapter<GetRoomInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomInfoRes> CREATOR = null;
    public static final String DEFAULT_ENTRANCE_URL = "";
    public static final Boolean DEFAULT_IS_IN_NOTIFY_TIME = null;
    public static final String DEFAULT_JUMP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String entrance_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_in_notify_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String jump_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeOpenTask#ADAPTER", tag = 21)
    public final ThemeOpenTask theme_open_task;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.UpgradeData#ADAPTER", tag = 10)
    public final UpgradeData upgrade_data;

    public static final class Builder extends Message.Builder<GetRoomInfoRes, Builder> {
        public String entrance_url;
        public boolean is_in_notify_time;
        public String jump_url;
        public Result result;
        public ThemeOpenTask theme_open_task;
        public UpgradeData upgrade_data;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomInfoRes build() {
            return new GetRoomInfoRes(this.result, this.upgrade_data, Boolean.valueOf(this.is_in_notify_time), this.entrance_url, this.jump_url, this.theme_open_task, super.buildUnknownFields());
        }

        public Builder entrance_url(String r1) {
            this.entrance_url = r1;
            return this;
        }

        public Builder is_in_notify_time(Boolean r1) {
            this.is_in_notify_time = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_open_task(ThemeOpenTask r1) {
            this.theme_open_task = r1;
            return this;
        }

        public Builder upgrade_data(UpgradeData r1) {
            this.upgrade_data = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_IN_NOTIFY_TIME = Boolean.FALSE;
    }

    public GetRoomInfoRes(Result r9, UpgradeData r10, Boolean r11, String r12, String r13, ThemeOpenTask r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetRoomInfoRes(Result r2, UpgradeData r3, Boolean r4, String r5, String r6, ThemeOpenTask r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.upgrade_data = r3;
        this.is_in_notify_time = r4;
        this.entrance_url = r5;
        this.jump_url = r6;
        this.theme_open_task = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomInfoRes) == true) goto L8;
        return false;
    L8:
        GetRoomInfoRes r6 = (GetRoomInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.upgrade_data, r6.upgrade_data) == false) goto L23;
        if (Internal.equals(this.is_in_notify_time, r6.is_in_notify_time) == false) goto L23;
        if (Internal.equals(this.entrance_url, r6.entrance_url) == false) goto L23;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L23;
        if (Internal.equals(this.theme_open_task, r6.theme_open_task) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UpgradeData r6 = this.upgrade_data;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_in_notify_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.entrance_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.jump_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ThemeOpenTask r18 = this.theme_open_task;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.upgrade_data = this.upgrade_data;
        r0.is_in_notify_time = this.is_in_notify_time.booleanValue();
        r0.entrance_url = this.entrance_url;
        r0.jump_url = this.jump_url;
        r0.theme_open_task = this.theme_open_task;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
