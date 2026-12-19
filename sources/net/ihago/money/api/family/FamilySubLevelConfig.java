package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilySubLevelConfig extends AndroidMessage<FamilySubLevelConfig, Builder> {
    public static final ProtoAdapter<FamilySubLevelConfig> ADAPTER = null;
    public static final Parcelable.Creator<FamilySubLevelConfig> CREATOR = null;
    public static final String DEFAULT_FAMILY_BIG_MEDAL = "";
    public static final String DEFAULT_FAMILY_LITTLE_MEDAL = "";
    public static final Long DEFAULT_SUB_LV = null;
    public static final Long DEFAULT_SUB_LV_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String family_big_medal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String family_little_medal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sub_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sub_lv_score;

    public static final class Builder extends Message.Builder<FamilySubLevelConfig, Builder> {
        public String family_big_medal;
        public String family_little_medal;
        public long sub_lv;
        public long sub_lv_score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilySubLevelConfig build() {
            return new FamilySubLevelConfig(Long.valueOf(this.sub_lv), Long.valueOf(this.sub_lv_score), this.family_big_medal, this.family_little_medal, super.buildUnknownFields());
        }

        public Builder family_big_medal(String r1) {
            this.family_big_medal = r1;
            return this;
        }

        public Builder family_little_medal(String r1) {
            this.family_little_medal = r1;
            return this;
        }

        public Builder sub_lv(Long r3) {
            this.sub_lv = r3.longValue();
            return this;
        }

        public Builder sub_lv_score(Long r3) {
            this.sub_lv_score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilySubLevelConfig> r0 = ProtoAdapter.newMessageAdapter(FamilySubLevelConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SUB_LV = 0L;
        DEFAULT_SUB_LV_SCORE = 0L;
    }

    public FamilySubLevelConfig(Long r7, Long r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FamilySubLevelConfig(Long r2, Long r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.sub_lv = r2;
        this.sub_lv_score = r3;
        this.family_big_medal = r4;
        this.family_little_medal = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilySubLevelConfig) == true) goto L8;
        return false;
    L8:
        FamilySubLevelConfig r6 = (FamilySubLevelConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sub_lv, r6.sub_lv) == false) goto L19;
        if (Internal.equals(this.sub_lv_score, r6.sub_lv_score) == false) goto L19;
        if (Internal.equals(this.family_big_medal, r6.family_big_medal) == false) goto L19;
        if (Internal.equals(this.family_little_medal, r6.family_little_medal) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sub_lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sub_lv_score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.family_big_medal;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.family_little_medal;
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
        r0.sub_lv = this.sub_lv.longValue();
        r0.sub_lv_score = this.sub_lv_score.longValue();
        r0.family_big_medal = this.family_big_medal;
        r0.family_little_medal = this.family_little_medal;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
