package net.ihago.money.api.ad3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Ad3DMsg extends AndroidMessage<Ad3DMsg, Builder> {
    public static final ProtoAdapter<Ad3DMsg> ADAPTER = null;
    public static final Parcelable.Creator<Ad3DMsg> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.ad3d.MotionAdDone#ADAPTER", tag = 10)
    public final MotionAdDone motion_ad_done;

    @WireField(adapter = "net.ihago.money.api.ad3d.PropsAdDone#ADAPTER", tag = 12)
    public final PropsAdDone props_ad_done;

    @WireField(adapter = "net.ihago.money.api.ad3d.SeatAdDone#ADAPTER", tag = 11)
    public final SeatAdDone seat_ad_done;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<Ad3DMsg, Builder> {
        public Header header;
        public MotionAdDone motion_ad_done;
        public PropsAdDone props_ad_done;
        public SeatAdDone seat_ad_done;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Ad3DMsg build() {
            return new Ad3DMsg(this.header, Integer.valueOf(this.uri), this.motion_ad_done, this.seat_ad_done, this.props_ad_done, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder motion_ad_done(MotionAdDone r1) {
            this.motion_ad_done = r1;
            return this;
        }

        public Builder props_ad_done(PropsAdDone r1) {
            this.props_ad_done = r1;
            return this;
        }

        public Builder seat_ad_done(SeatAdDone r1) {
            this.seat_ad_done = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Ad3DMsg> r0 = ProtoAdapter.newMessageAdapter(Ad3DMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public Ad3DMsg(Header r8, Integer r9, MotionAdDone r10, SeatAdDone r11, PropsAdDone r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Ad3DMsg(Header r2, Integer r3, MotionAdDone r4, SeatAdDone r5, PropsAdDone r6, ByteString r7) {
        super(ADAPTER, r7);
        this.header = r2;
        this.uri = r3;
        this.motion_ad_done = r4;
        this.seat_ad_done = r5;
        this.props_ad_done = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Ad3DMsg) == true) goto L8;
        return false;
    L8:
        Ad3DMsg r6 = (Ad3DMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(this.motion_ad_done, r6.motion_ad_done) == false) goto L21;
        if (Internal.equals(this.seat_ad_done, r6.seat_ad_done) == false) goto L21;
        if (Internal.equals(this.props_ad_done, r6.props_ad_done) == false) goto L21;
        return true;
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
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        MotionAdDone r9 = this.motion_ad_done;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SeatAdDone r12 = this.seat_ad_done;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PropsAdDone r15 = this.props_ad_done;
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
        r0.uri = this.uri.intValue();
        r0.motion_ad_done = this.motion_ad_done;
        r0.seat_ad_done = this.seat_ad_done;
        r0.props_ad_done = this.props_ad_done;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
