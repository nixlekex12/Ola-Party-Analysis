package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PkNotify extends AndroidMessage<PkNotify, Builder> {
    public static final ProtoAdapter<PkNotify> ADAPTER = null;
    public static final Parcelable.Creator<PkNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.show.api.pk.ConnectNotify#ADAPTER", tag = 13)
    public final ConnectNotify connect_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.show.api.pk.MatchResultNotify#ADAPTER", tag = 14)
    public final MatchResultNotify match_result_notify;

    @WireField(adapter = "net.ihago.show.api.pk.PKActivityEntryNotify#ADAPTER", tag = 12)
    public final PKActivityEntryNotify pk_activity_entry;

    @WireField(adapter = "net.ihago.show.api.pk.PKAnchorEntranceNotify#ADAPTER", tag = 15)
    public final PKAnchorEntranceNotify pk_anchor_entrance;

    @WireField(adapter = "net.ihago.show.api.pk.PkChangeNotify#ADAPTER", tag = 11)
    public final PkChangeNotify pk_change;

    @WireField(adapter = "net.ihago.show.api.pk.PkInviteNotify#ADAPTER", tag = 10)
    public final PkInviteNotify pk_invite;

    @WireField(adapter = "net.ihago.show.api.pk.ToggleMediaNotify#ADAPTER", tag = 16)
    public final ToggleMediaNotify toggle_media_notify;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<PkNotify, Builder> {
        public ConnectNotify connect_notify;
        public Header header;
        public MatchResultNotify match_result_notify;
        public PKActivityEntryNotify pk_activity_entry;
        public PKAnchorEntranceNotify pk_anchor_entrance;
        public PkChangeNotify pk_change;
        public PkInviteNotify pk_invite;
        public ToggleMediaNotify toggle_media_notify;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkNotify build() {
            return new PkNotify(this.header, Integer.valueOf(this.uri), this.pk_invite, this.pk_change, this.pk_activity_entry, this.connect_notify, this.match_result_notify, this.pk_anchor_entrance, this.toggle_media_notify, super.buildUnknownFields());
        }

        public Builder connect_notify(ConnectNotify r1) {
            this.connect_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder match_result_notify(MatchResultNotify r1) {
            this.match_result_notify = r1;
            return this;
        }

        public Builder pk_activity_entry(PKActivityEntryNotify r1) {
            this.pk_activity_entry = r1;
            return this;
        }

        public Builder pk_anchor_entrance(PKAnchorEntranceNotify r1) {
            this.pk_anchor_entrance = r1;
            return this;
        }

        public Builder pk_change(PkChangeNotify r1) {
            this.pk_change = r1;
            return this;
        }

        public Builder pk_invite(PkInviteNotify r1) {
            this.pk_invite = r1;
            return this;
        }

        public Builder toggle_media_notify(ToggleMediaNotify r1) {
            this.toggle_media_notify = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PkNotify> r0 = ProtoAdapter.newMessageAdapter(PkNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public PkNotify(Header r12, Integer r13, PkInviteNotify r14, PkChangeNotify r15, PKActivityEntryNotify r16, ConnectNotify r17, MatchResultNotify r18, PKAnchorEntranceNotify r19, ToggleMediaNotify r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public PkNotify(Header r2, Integer r3, PkInviteNotify r4, PkChangeNotify r5, PKActivityEntryNotify r6, ConnectNotify r7, MatchResultNotify r8, PKAnchorEntranceNotify r9, ToggleMediaNotify r10, ByteString r11) {
        super(ADAPTER, r11);
        this.header = r2;
        this.uri = r3;
        this.pk_invite = r4;
        this.pk_change = r5;
        this.pk_activity_entry = r6;
        this.connect_notify = r7;
        this.match_result_notify = r8;
        this.pk_anchor_entrance = r9;
        this.toggle_media_notify = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkNotify) == true) goto L8;
        return false;
    L8:
        PkNotify r6 = (PkNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L29;
        if (Internal.equals(this.uri, r6.uri) == false) goto L29;
        if (Internal.equals(this.pk_invite, r6.pk_invite) == false) goto L29;
        if (Internal.equals(this.pk_change, r6.pk_change) == false) goto L29;
        if (Internal.equals(this.pk_activity_entry, r6.pk_activity_entry) == false) goto L29;
        if (Internal.equals(this.connect_notify, r6.connect_notify) == false) goto L29;
        if (Internal.equals(this.match_result_notify, r6.match_result_notify) == false) goto L29;
        if (Internal.equals(this.pk_anchor_entrance, r6.pk_anchor_entrance) == false) goto L29;
        if (Internal.equals(this.toggle_media_notify, r6.toggle_media_notify) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PkInviteNotify r9 = this.pk_invite;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PkChangeNotify r12 = this.pk_change;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PKActivityEntryNotify r15 = this.pk_activity_entry;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ConnectNotify r18 = this.connect_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        MatchResultNotify r21 = this.match_result_notify;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        PKAnchorEntranceNotify r24 = this.pk_anchor_entrance;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        ToggleMediaNotify r27 = this.toggle_media_notify;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L41:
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
        r0.uri = this.uri.intValue();
        r0.pk_invite = this.pk_invite;
        r0.pk_change = this.pk_change;
        r0.pk_activity_entry = this.pk_activity_entry;
        r0.connect_notify = this.connect_notify;
        r0.match_result_notify = this.match_result_notify;
        r0.pk_anchor_entrance = this.pk_anchor_entrance;
        r0.toggle_media_notify = this.toggle_media_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
