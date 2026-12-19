package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AddFixedPosChReq extends AndroidMessage<AddFixedPosChReq, Builder> {
    public static final ProtoAdapter<AddFixedPosChReq> ADAPTER = null;
    public static final Parcelable.Creator<AddFixedPosChReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.AddFixedPosChReq$FixedPosCh#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FixedPosCh> fixedPosChs;

    public static final class Builder extends Message.Builder<AddFixedPosChReq, Builder> {
        public List<FixedPosCh> fixedPosChs;

        public Builder() {
            this.fixedPosChs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddFixedPosChReq build() {
            return new AddFixedPosChReq(this.fixedPosChs, super.buildUnknownFields());
        }

        public Builder fixedPosChs(List<FixedPosCh> r1) {
            Internal.checkElementsNotNull(r1);
            this.fixedPosChs = r1;
            return this;
        }
    }

    public static final class FixedPosCh extends AndroidMessage<FixedPosCh, Builder> {
        public static final ProtoAdapter<FixedPosCh> ADAPTER = null;
        public static final Parcelable.Creator<FixedPosCh> CREATOR = null;
        public static final String DEFAULT_CID = "";
        public static final Integer DEFAULT_LABEL = null;
        public static final Long DEFAULT_TABID = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String cid;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
        public final Integer label;

        @WireField(adapter = "net.ihago.room.api.rrec.AddFixedPosChReq$PosTime#ADAPTER", tag = 2)
        public final PosTime posTime;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
        public final Long tabId;

        public static final class Builder extends Message.Builder<FixedPosCh, Builder> {
            public String cid;
            public int label;
            public PosTime posTime;
            public long tabId;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public FixedPosCh build() {
                return new FixedPosCh(this.cid, this.posTime, Long.valueOf(this.tabId), Integer.valueOf(this.label), super.buildUnknownFields());
            }

            public Builder cid(String r1) {
                this.cid = r1;
                return this;
            }

            public Builder label(Integer r1) {
                this.label = r1.intValue();
                return this;
            }

            public Builder posTime(PosTime r1) {
                this.posTime = r1;
                return this;
            }

            public Builder tabId(Long r3) {
                this.tabId = r3.longValue();
                return this;
            }
        }

        static {
            ProtoAdapter<FixedPosCh> r0 = ProtoAdapter.newMessageAdapter(FixedPosCh.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_TABID = 0L;
            DEFAULT_LABEL = 0;
        }

        public FixedPosCh(String r7, PosTime r8, Long r9, Integer r10) {
            this(r7, r8, r9, r10, ByteString.EMPTY);
        }

        public FixedPosCh(String r2, PosTime r3, Long r4, Integer r5, ByteString r6) {
            super(ADAPTER, r6);
            this.cid = r2;
            this.posTime = r3;
            this.tabId = r4;
            this.label = r5;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof FixedPosCh) == true) goto L8;
            return false;
        L8:
            FixedPosCh r6 = (FixedPosCh) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L19:
            return false;
        L11:
            if (Internal.equals(this.cid, r6.cid) == false) goto L19;
            if (Internal.equals(this.posTime, r6.posTime) == false) goto L19;
            if (Internal.equals(this.tabId, r6.tabId) == false) goto L19;
            if (Internal.equals(this.label, r6.label) == false) goto L19;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L21;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.cid;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            PosTime r6 = this.posTime;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Long r9 = this.tabId;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Integer r12 = this.label;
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
            r0.cid = this.cid;
            r0.posTime = this.posTime;
            r0.tabId = this.tabId.longValue();
            r0.label = this.label.intValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    public static final class PosTime extends AndroidMessage<PosTime, Builder> {
        public static final ProtoAdapter<PosTime> ADAPTER = null;
        public static final Parcelable.Creator<PosTime> CREATOR = null;
        public static final Long DEFAULT_ENDTIME = null;
        public static final Integer DEFAULT_POS = null;
        public static final Long DEFAULT_STARTTIME = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
        public final Long endTime;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
        public final Integer pos;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
        public final Long startTime;

        public static final class Builder extends Message.Builder<PosTime, Builder> {
            public long endTime;
            public int pos;
            public long startTime;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public PosTime build() {
                return new PosTime(Integer.valueOf(this.pos), Long.valueOf(this.startTime), Long.valueOf(this.endTime), super.buildUnknownFields());
            }

            public Builder endTime(Long r3) {
                this.endTime = r3.longValue();
                return this;
            }

            public Builder pos(Integer r1) {
                this.pos = r1.intValue();
                return this;
            }

            public Builder startTime(Long r3) {
                this.startTime = r3.longValue();
                return this;
            }
        }

        static {
            ProtoAdapter<PosTime> r0 = ProtoAdapter.newMessageAdapter(PosTime.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_POS = 0;
            DEFAULT_STARTTIME = 0L;
            DEFAULT_ENDTIME = 0L;
        }

        public PosTime(Integer r2, Long r3, Long r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public PosTime(Integer r2, Long r3, Long r4, ByteString r5) {
            super(ADAPTER, r5);
            this.pos = r2;
            this.startTime = r3;
            this.endTime = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof PosTime) == true) goto L8;
            return false;
        L8:
            PosTime r6 = (PosTime) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.pos, r6.pos) == false) goto L17;
            if (Internal.equals(this.startTime, r6.startTime) == false) goto L17;
            if (Internal.equals(this.endTime, r6.endTime) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            Integer r2 = this.pos;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Long r6 = this.startTime;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Long r9 = this.endTime;
            if (r9 == null) goto L15;
            r3 = r9.hashCode();
        L15:
            int r10 = r8 + r3;
            this.hashCode = r10;
            return r10;
        L11:
            r7 = 0;
            goto L12
        L7:
            r4 = 0;
            goto L8
        L17:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.pos = this.pos.intValue();
            r0.startTime = this.startTime.longValue();
            r0.endTime = this.endTime.longValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<AddFixedPosChReq> r0 = ProtoAdapter.newMessageAdapter(AddFixedPosChReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AddFixedPosChReq(List<FixedPosCh> r2) {
        this(r2, ByteString.EMPTY);
    }

    public AddFixedPosChReq(List<FixedPosCh> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.fixedPosChs = Internal.immutableCopyOf("fixedPosChs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddFixedPosChReq) == true) goto L8;
        return false;
    L8:
        AddFixedPosChReq r6 = (AddFixedPosChReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.fixedPosChs.equals(r6.fixedPosChs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.fixedPosChs.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.fixedPosChs = Internal.copyOf(this.fixedPosChs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
