package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MeetupNotify extends AndroidMessage<MeetupNotify, Builder> {
    public static final ProtoAdapter<MeetupNotify> ADAPTER = null;
    public static final Parcelable.Creator<MeetupNotify> CREATOR = null;
    public static final URI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.api.rrec.FoundPartyMasterNotify#ADAPTER", tag = 10)
    public final FoundPartyMasterNotify found_party_master;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.api.rrec.ReportGameConveneStatusNotifyMsg#ADAPTER", tag = 11)
    public final ReportGameConveneStatusNotifyMsg report_game_convene_status_msg;

    @WireField(adapter = "net.ihago.room.api.rrec.MeetupNotify$URI#ADAPTER", tag = 2)
    public final URI uri;

    public static final class Builder extends Message.Builder<MeetupNotify, Builder> {
        private int _uri_value;
        public FoundPartyMasterNotify found_party_master;
        public Header header;
        public ReportGameConveneStatusNotifyMsg report_game_convene_status_msg;
        public URI uri;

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
        public MeetupNotify build() {
            return new MeetupNotify(this.header, this.uri, this._uri_value, this.found_party_master, this.report_game_convene_status_msg, super.buildUnknownFields());
        }

        public Builder found_party_master(FoundPartyMasterNotify r1) {
            this.found_party_master = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder report_game_convene_status_msg(ReportGameConveneStatusNotifyMsg r1) {
            this.report_game_convene_status_msg = r1;
            return this;
        }

        public Builder uri(URI r2) {
            this.uri = r2;
            if (r2 == URI.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    public static final enum URI extends Enum<URI> implements WireEnum {
        private static final /* synthetic */ URI[] $VALUES = null;
        public static final ProtoAdapter<URI> ADAPTER = null;
        public static final URI DO_NOT_USE = null;
        public static final URI FOUND_PARTY_MASTER = null;
        public static final URI LEVEL3D_RECOM = null;
        public static final URI REPORT_GAME_CONVENE_STATUS = null;
        public static final URI UNRECOGNIZED = null;
        private final int value;

        static {
            URI r0 = new URI("DO_NOT_USE", 0, 0);
            DO_NOT_USE = r0;
            URI r1 = new URI("FOUND_PARTY_MASTER", 1, 1);
            FOUND_PARTY_MASTER = r1;
            URI r3 = new URI("REPORT_GAME_CONVENE_STATUS", 2, 2);
            REPORT_GAME_CONVENE_STATUS = r3;
            URI r5 = new URI("LEVEL3D_RECOM", 3, 3);
            LEVEL3D_RECOM = r5;
            URI r7 = new URI("UNRECOGNIZED", 4, -1);
            UNRECOGNIZED = r7;
            $VALUES = new URI[]{r0, r1, r3, r5, r7};
            ADAPTER = ProtoAdapter.newEnumAdapter(URI.class);
        }

        private URI(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static URI fromValue(int r1) {
            if (r1 == 0) goto L18;
            if (r1 == 1) goto L16;
            if (r1 == 2) goto L14;
            if (r1 == 3) goto L12;
            return UNRECOGNIZED;
        L12:
            return LEVEL3D_RECOM;
        L14:
            return REPORT_GAME_CONVENE_STATUS;
        L16:
            return FOUND_PARTY_MASTER;
        L18:
            return DO_NOT_USE;
        }

        public static URI valueOf(String r1) {
            return (URI) Enum.valueOf(URI.class, r1);
        }

        public static URI[] values() {
            return (URI[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<MeetupNotify> r0 = ProtoAdapter.newMessageAdapter(MeetupNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = URI.DO_NOT_USE;
    }

    public MeetupNotify(Header r8, URI r9, int r10, FoundPartyMasterNotify r11, ReportGameConveneStatusNotifyMsg r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MeetupNotify(Header r2, URI r3, int r4, FoundPartyMasterNotify r5, ReportGameConveneStatusNotifyMsg r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.found_party_master = r5;
        this.report_game_convene_status_msg = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MeetupNotify) == true) goto L8;
        return false;
    L8:
        MeetupNotify r6 = (MeetupNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L21;
        if (Internal.equals(this.found_party_master, r6.found_party_master) == false) goto L21;
        if (Internal.equals(this.report_game_convene_status_msg, r6.report_game_convene_status_msg) == false) goto L21;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        URI r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        FoundPartyMasterNotify r9 = this.found_party_master;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ReportGameConveneStatusNotifyMsg r12 = this.report_game_convene_status_msg;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.found_party_master = this.found_party_master;
        r0.report_game_convene_status_msg = this.report_game_convene_status_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
