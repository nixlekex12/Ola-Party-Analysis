package net.ihago.game.srv.result;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportGameInnerStatusReq extends AndroidMessage<ReportGameInnerStatusReq, Builder> {
    public static final ProtoAdapter<ReportGameInnerStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportGameInnerStatusReq> CREATOR = null;
    public static final String DEFAULT_CROOMID = "";
    public static final String DEFAULT_EXPPARAM = "";
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_GINNERSTATUS = null;
    public static final String DEFAULT_GROOMID = "";
    public static final Boolean DEFAULT_PAID = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ExpParam;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cRoomId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long gInnerStatus;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String gRoomId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean paid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public final List<Long> players;

    public static final class Builder extends Message.Builder<ReportGameInnerStatusReq, Builder> {
        public String ExpParam;
        public String cRoomId;
        public String gId;
        public long gInnerStatus;
        public String gRoomId;
        public boolean paid;
        public List<Long> players;

        public Builder() {
            this.players = Internal.newMutableList();
        }

        public Builder ExpParam(String r1) {
            this.ExpParam = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportGameInnerStatusReq build() {
            return new ReportGameInnerStatusReq(Long.valueOf(this.gInnerStatus), this.gId, this.gRoomId, this.cRoomId, this.players, Boolean.valueOf(this.paid), this.ExpParam, super.buildUnknownFields());
        }

        public Builder cRoomId(String r1) {
            this.cRoomId = r1;
            return this;
        }

        public Builder gId(String r1) {
            this.gId = r1;
            return this;
        }

        public Builder gInnerStatus(Long r3) {
            this.gInnerStatus = r3.longValue();
            return this;
        }

        public Builder gRoomId(String r1) {
            this.gRoomId = r1;
            return this;
        }

        public Builder paid(Boolean r1) {
            this.paid = r1.booleanValue();
            return this;
        }

        public Builder players(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.players = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportGameInnerStatusReq> r0 = ProtoAdapter.newMessageAdapter(ReportGameInnerStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GINNERSTATUS = 0L;
        DEFAULT_PAID = Boolean.FALSE;
    }

    public ReportGameInnerStatusReq(Long r10, String r11, String r12, String r13, List<Long> r14, Boolean r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ReportGameInnerStatusReq(Long r2, String r3, String r4, String r5, List<Long> r6, Boolean r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.gInnerStatus = r2;
        this.gId = r3;
        this.gRoomId = r4;
        this.cRoomId = r5;
        this.players = Internal.immutableCopyOf("players", r6);
        this.paid = r7;
        this.ExpParam = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportGameInnerStatusReq) == true) goto L8;
        return false;
    L8:
        ReportGameInnerStatusReq r6 = (ReportGameInnerStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.gInnerStatus, r6.gInnerStatus) == false) goto L25;
        if (Internal.equals(this.gId, r6.gId) == false) goto L25;
        if (Internal.equals(this.gRoomId, r6.gRoomId) == false) goto L25;
        if (Internal.equals(this.cRoomId, r6.cRoomId) == false) goto L25;
        if (this.players.equals(r6.players) == false) goto L25;
        if (Internal.equals(this.paid, r6.paid) == false) goto L25;
        if (Internal.equals(this.ExpParam, r6.ExpParam) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.gInnerStatus;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gId;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gRoomId;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cRoomId;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.players.hashCode()) * 37;
        Boolean r15 = this.paid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.ExpParam;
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
        r0.gInnerStatus = this.gInnerStatus.longValue();
        r0.gId = this.gId;
        r0.gRoomId = this.gRoomId;
        r0.cRoomId = this.cRoomId;
        r0.players = Internal.copyOf(this.players);
        r0.paid = this.paid.booleanValue();
        r0.ExpParam = this.ExpParam;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
