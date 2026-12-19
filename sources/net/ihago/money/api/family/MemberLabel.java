package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MemberLabel extends AndroidMessage<MemberLabel, Builder> {
    public static final ProtoAdapter<MemberLabel> ADAPTER = null;
    public static final Parcelable.Creator<MemberLabel> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_DIY_LABEL = "";
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_JUM_URL = "";
    public static final String DEFAULT_LABEL = "";
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String diy_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String jum_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long score;

    public static final class Builder extends Message.Builder<MemberLabel, Builder> {
        public String bg_url;
        public String diy_label;
        public String icon;
        public long id;
        public String jum_url;
        public String label;
        public long score;

        public Builder() {
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MemberLabel build() {
            return new MemberLabel(Long.valueOf(this.id), this.icon, this.bg_url, this.label, this.diy_label, Long.valueOf(this.score), this.jum_url, super.buildUnknownFields());
        }

        public Builder diy_label(String r1) {
            this.diy_label = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder jum_url(String r1) {
            this.jum_url = r1;
            return this;
        }

        public Builder label(String r1) {
            this.label = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MemberLabel> r0 = ProtoAdapter.newMessageAdapter(MemberLabel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_SCORE = 0L;
    }

    public MemberLabel(Long r10, String r11, String r12, String r13, String r14, Long r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public MemberLabel(Long r2, String r3, String r4, String r5, String r6, Long r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.id = r2;
        this.icon = r3;
        this.bg_url = r4;
        this.label = r5;
        this.diy_label = r6;
        this.score = r7;
        this.jum_url = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MemberLabel) == true) goto L8;
        return false;
    L8:
        MemberLabel r6 = (MemberLabel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L25;
        if (Internal.equals(this.label, r6.label) == false) goto L25;
        if (Internal.equals(this.diy_label, r6.diy_label) == false) goto L25;
        if (Internal.equals(this.score, r6.score) == false) goto L25;
        if (Internal.equals(this.jum_url, r6.jum_url) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.bg_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.label;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.diy_label;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.score;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.jum_url;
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
        r0.id = this.id.longValue();
        r0.icon = this.icon;
        r0.bg_url = this.bg_url;
        r0.label = this.label;
        r0.diy_label = this.diy_label;
        r0.score = this.score.longValue();
        r0.jum_url = this.jum_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
