package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BoxRewardNotify extends AndroidMessage<BoxRewardNotify, Builder> {
    public static final ProtoAdapter<BoxRewardNotify> ADAPTER = null;
    public static final Parcelable.Creator<BoxRewardNotify> CREATOR = null;
    public static final String DEFAULT_BG_PIC = "";
    public static final Long DEFAULT_FIX_DATE = null;
    public static final Integer DEFAULT_LV = null;
    public static final String DEFAULT_RES_URL = "";
    public static final Long DEFAULT_SEQ_NUM = null;
    public static final String DEFAULT_TIPS = "";
    public static final Long DEFAULT_TTL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String bg_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long fix_date;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String res_url;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<Reward> reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long seq_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long ttl;

    public static final class Builder extends Message.Builder<BoxRewardNotify, Builder> {
        public String bg_pic;
        public long fix_date;
        public int lv;
        public String res_url;
        public List<Reward> reward;
        public long seq_num;
        public String tips;
        public long ttl;

        public Builder() {
            this.reward = Internal.newMutableList();
        }

        public Builder bg_pic(String r1) {
            this.bg_pic = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BoxRewardNotify build() {
            return new BoxRewardNotify(this.res_url, this.tips, Long.valueOf(this.ttl), Integer.valueOf(this.lv), this.reward, Long.valueOf(this.fix_date), this.bg_pic, Long.valueOf(this.seq_num), super.buildUnknownFields());
        }

        public Builder fix_date(Long r3) {
            this.fix_date = r3.longValue();
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder res_url(String r1) {
            this.res_url = r1;
            return this;
        }

        public Builder reward(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward = r1;
            return this;
        }

        public Builder seq_num(Long r3) {
            this.seq_num = r3.longValue();
            return this;
        }

        public Builder tips(String r1) {
            this.tips = r1;
            return this;
        }

        public Builder ttl(Long r3) {
            this.ttl = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BoxRewardNotify> r0 = ProtoAdapter.newMessageAdapter(BoxRewardNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TTL = 0L;
        DEFAULT_LV = 0;
        DEFAULT_FIX_DATE = 0L;
        DEFAULT_SEQ_NUM = 0L;
    }

    public BoxRewardNotify(String r11, String r12, Long r13, Integer r14, List<Reward> r15, Long r16, String r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public BoxRewardNotify(String r2, String r3, Long r4, Integer r5, List<Reward> r6, Long r7, String r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.res_url = r2;
        this.tips = r3;
        this.ttl = r4;
        this.lv = r5;
        this.reward = Internal.immutableCopyOf("reward", r6);
        this.fix_date = r7;
        this.bg_pic = r8;
        this.seq_num = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BoxRewardNotify) == true) goto L8;
        return false;
    L8:
        BoxRewardNotify r6 = (BoxRewardNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.res_url, r6.res_url) == false) goto L27;
        if (Internal.equals(this.tips, r6.tips) == false) goto L27;
        if (Internal.equals(this.ttl, r6.ttl) == false) goto L27;
        if (Internal.equals(this.lv, r6.lv) == false) goto L27;
        if (this.reward.equals(r6.reward) == false) goto L27;
        if (Internal.equals(this.fix_date, r6.fix_date) == false) goto L27;
        if (Internal.equals(this.bg_pic, r6.bg_pic) == false) goto L27;
        if (Internal.equals(this.seq_num, r6.seq_num) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.res_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.tips;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ttl;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.lv;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.reward.hashCode()) * 37;
        Long r15 = this.fix_date;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bg_pic;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.seq_num;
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
        r0.res_url = this.res_url;
        r0.tips = this.tips;
        r0.ttl = this.ttl.longValue();
        r0.lv = this.lv.intValue();
        r0.reward = Internal.copyOf(this.reward);
        r0.fix_date = this.fix_date.longValue();
        r0.bg_pic = this.bg_pic;
        r0.seq_num = this.seq_num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
