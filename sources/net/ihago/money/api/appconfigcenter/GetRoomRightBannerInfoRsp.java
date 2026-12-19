package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomRightBannerInfoRsp extends AndroidMessage<GetRoomRightBannerInfoRsp, Builder> {
    public static final ProtoAdapter<GetRoomRightBannerInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomRightBannerInfoRsp> CREATOR = null;
    public static final Integer DEFAULT_INFO_CODE = null;
    public static final Integer DEFAULT_RET_CODE = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomRightBannerInfo#ADAPTER", tag = 11)
    public final RoomRightBannerInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer info_code;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomRightBannerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<RoomRightBannerInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer ret_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long version;

    public static final class Builder extends Message.Builder<GetRoomRightBannerInfoRsp, Builder> {
        public RoomRightBannerInfo info;
        public int info_code;
        public List<RoomRightBannerInfo> infos;
        public int ret_code;
        public long sequence;
        public long version;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomRightBannerInfoRsp build() {
            return new GetRoomRightBannerInfoRsp(Long.valueOf(this.sequence), Integer.valueOf(this.ret_code), Integer.valueOf(this.info_code), this.info, Long.valueOf(this.version), this.infos, super.buildUnknownFields());
        }

        public Builder info(RoomRightBannerInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder info_code(Integer r1) {
            this.info_code = r1.intValue();
            return this;
        }

        public Builder infos(List<RoomRightBannerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder ret_code(Integer r1) {
            this.ret_code = r1.intValue();
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomRightBannerInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetRoomRightBannerInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_RET_CODE = 0;
        DEFAULT_INFO_CODE = 0;
        DEFAULT_VERSION = 0L;
    }

    public GetRoomRightBannerInfoRsp(Long r9, Integer r10, Integer r11, RoomRightBannerInfo r12, Long r13, List<RoomRightBannerInfo> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetRoomRightBannerInfoRsp(Long r2, Integer r3, Integer r4, RoomRightBannerInfo r5, Long r6, List<RoomRightBannerInfo> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.sequence = r2;
        this.ret_code = r3;
        this.info_code = r4;
        this.info = r5;
        this.version = r6;
        this.infos = Internal.immutableCopyOf("infos", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomRightBannerInfoRsp) == true) goto L8;
        return false;
    L8:
        GetRoomRightBannerInfoRsp r6 = (GetRoomRightBannerInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.ret_code, r6.ret_code) == false) goto L23;
        if (Internal.equals(this.info_code, r6.info_code) == false) goto L23;
        if (Internal.equals(this.info, r6.info) == false) goto L23;
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        if (this.infos.equals(r6.infos) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.ret_code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.info_code;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RoomRightBannerInfo r12 = this.info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.version;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.infos.hashCode();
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
        r0.sequence = this.sequence.longValue();
        r0.ret_code = this.ret_code.intValue();
        r0.info_code = this.info_code.intValue();
        r0.info = this.info;
        r0.version = this.version.longValue();
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
