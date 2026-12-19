package net.ihago.act.api.luckygift;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LuckyNotify extends AndroidMessage<LuckyNotify, Builder> {
    public static final ProtoAdapter<LuckyNotify> ADAPTER = null;
    public static final Parcelable.Creator<LuckyNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.act.api.luckygift.PropLevelNotify#ADAPTER", tag = 12)
    public final PropLevelNotify prop_level_notify;

    @WireField(adapter = "net.ihago.act.api.luckygift.RoomNotify#ADAPTER", tag = 11)
    public final RoomNotify room_notify;

    @WireField(adapter = "net.ihago.act.api.luckygift.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "net.ihago.act.api.luckygift.WinToastNotify#ADAPTER", tag = 10)
    public final WinToastNotify win_notify;

    public static final class Builder extends Message.Builder<LuckyNotify, Builder> {
        private int _uri_value;
        public Header header;
        public PropLevelNotify prop_level_notify;
        public RoomNotify room_notify;
        public Uri uri;
        public WinToastNotify win_notify;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LuckyNotify build() {
            return new LuckyNotify(this.header, this.uri, this._uri_value, this.win_notify, this.room_notify, this.prop_level_notify, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder prop_level_notify(PropLevelNotify r1) {
            this.prop_level_notify = r1;
            return this;
        }

        public Builder room_notify(RoomNotify r1) {
            this.room_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder win_notify(WinToastNotify r1) {
            this.win_notify = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LuckyNotify> r0 = ProtoAdapter.newMessageAdapter(LuckyNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.UriNone;
    }

    public LuckyNotify(Header r9, Uri r10, int r11, WinToastNotify r12, RoomNotify r13, PropLevelNotify r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public LuckyNotify(Header r2, Uri r3, int r4, WinToastNotify r5, RoomNotify r6, PropLevelNotify r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.win_notify = r5;
        this.room_notify = r6;
        this.prop_level_notify = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LuckyNotify) == true) goto L8;
        return false;
    L8:
        LuckyNotify r6 = (LuckyNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L23;
        if (Internal.equals(this.win_notify, r6.win_notify) == false) goto L23;
        if (Internal.equals(this.room_notify, r6.room_notify) == false) goto L23;
        if (Internal.equals(this.prop_level_notify, r6.prop_level_notify) == false) goto L23;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        WinToastNotify r9 = this.win_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RoomNotify r12 = this.room_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PropLevelNotify r15 = this.prop_level_notify;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.win_notify = this.win_notify;
        r0.room_notify = this.room_notify;
        r0.prop_level_notify = this.prop_level_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
