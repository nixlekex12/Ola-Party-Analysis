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
public final class AlgorithmRecomV2Req extends AndroidMessage<AlgorithmRecomV2Req, Builder> {
    public static final ProtoAdapter<AlgorithmRecomV2Req> ADAPTER = null;
    public static final Parcelable.Creator<AlgorithmRecomV2Req> CREATOR = null;
    public static final String DEFAULT_APP_VERSION = "";
    public static final String DEFAULT_CHANNEL = "";
    public static final String DEFAULT_CONTEXT = "";
    public static final Integer DEFAULT_NUM = null;
    public static final Integer DEFAULT_OFFSET = null;
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String app_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public final List<String> excludes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 4)
    public final Integer num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 5)
    public final Integer offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
    public final Long ts;

    @WireField(adapter = "net.ihago.room.api.rrec.AlgorithmUser#ADAPTER", tag = 3)
    public final AlgorithmUser user;

    public static final class Builder extends Message.Builder<AlgorithmRecomV2Req, Builder> {
        public String app_version;
        public String channel;
        public String context;
        public List<String> excludes;
        public int num;
        public int offset;
        public long ts;
        public AlgorithmUser user;

        public Builder() {
            this.excludes = Internal.newMutableList();
        }

        public Builder app_version(String r1) {
            this.app_version = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AlgorithmRecomV2Req build() {
            return new AlgorithmRecomV2Req(this.context, Long.valueOf(this.ts), this.user, Integer.valueOf(this.num), Integer.valueOf(this.offset), this.app_version, this.excludes, this.channel, super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder context(String r1) {
            this.context = r1;
            return this;
        }

        public Builder excludes(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.excludes = r1;
            return this;
        }

        public Builder num(Integer r1) {
            this.num = r1.intValue();
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }

        public Builder user(AlgorithmUser r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AlgorithmRecomV2Req> r0 = ProtoAdapter.newMessageAdapter(AlgorithmRecomV2Req.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TS = 0L;
        DEFAULT_NUM = 0;
        DEFAULT_OFFSET = 0;
    }

    public AlgorithmRecomV2Req(String r11, Long r12, AlgorithmUser r13, Integer r14, Integer r15, String r16, List<String> r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public AlgorithmRecomV2Req(String r2, Long r3, AlgorithmUser r4, Integer r5, Integer r6, String r7, List<String> r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.context = r2;
        this.ts = r3;
        this.user = r4;
        this.num = r5;
        this.offset = r6;
        this.app_version = r7;
        this.excludes = Internal.immutableCopyOf("excludes", r8);
        this.channel = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AlgorithmRecomV2Req) == true) goto L8;
        return false;
    L8:
        AlgorithmRecomV2Req r6 = (AlgorithmRecomV2Req) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.context, r6.context) == false) goto L27;
        if (Internal.equals(this.ts, r6.ts) == false) goto L27;
        if (Internal.equals(this.user, r6.user) == false) goto L27;
        if (Internal.equals(this.num, r6.num) == false) goto L27;
        if (Internal.equals(this.offset, r6.offset) == false) goto L27;
        if (Internal.equals(this.app_version, r6.app_version) == false) goto L27;
        if (this.excludes.equals(r6.excludes) == false) goto L27;
        if (Internal.equals(this.channel, r6.channel) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.context;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        AlgorithmUser r9 = this.user;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.offset;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.app_version;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.excludes.hashCode()) * 37;
        String r21 = this.channel;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.context = this.context;
        r0.ts = this.ts.longValue();
        r0.user = this.user;
        r0.num = this.num.intValue();
        r0.offset = this.offset.intValue();
        r0.app_version = this.app_version;
        r0.excludes = Internal.copyOf(this.excludes);
        r0.channel = this.channel;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
