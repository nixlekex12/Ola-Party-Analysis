package net.ihago.ymicro.srv.cpadvanced;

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
public final class LevelSignTaskDetail extends AndroidMessage<LevelSignTaskDetail, Builder> {
    public static final ProtoAdapter<LevelSignTaskDetail> ADAPTER = null;
    public static final Parcelable.Creator<LevelSignTaskDetail> CREATOR = null;
    public static final String DEFAULT_IMAGE = "";
    public static final Integer DEFAULT_LEVEL = null;
    public static final String DEFAULT_TASK_ATTENUATION = "";
    public static final String DEFAULT_TASK_DETAIL = "";
    public static final String DEFAULT_TASK_SIMPLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Reward> big_emoji_rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String task_attenuation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String task_detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String task_simple;

    public static final class Builder extends Message.Builder<LevelSignTaskDetail, Builder> {
        public List<Reward> big_emoji_rewards;
        public String image;
        public int level;
        public String task_attenuation;
        public String task_detail;
        public String task_simple;

        public Builder() {
            this.big_emoji_rewards = Internal.newMutableList();
        }

        public Builder big_emoji_rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.big_emoji_rewards = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LevelSignTaskDetail build() {
            return new LevelSignTaskDetail(Integer.valueOf(this.level), this.image, this.task_simple, this.task_detail, this.task_attenuation, this.big_emoji_rewards, super.buildUnknownFields());
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder task_attenuation(String r1) {
            this.task_attenuation = r1;
            return this;
        }

        public Builder task_detail(String r1) {
            this.task_detail = r1;
            return this;
        }

        public Builder task_simple(String r1) {
            this.task_simple = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LevelSignTaskDetail> r0 = ProtoAdapter.newMessageAdapter(LevelSignTaskDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0;
    }

    public LevelSignTaskDetail(Integer r9, String r10, String r11, String r12, String r13, List<Reward> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public LevelSignTaskDetail(Integer r2, String r3, String r4, String r5, String r6, List<Reward> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.level = r2;
        this.image = r3;
        this.task_simple = r4;
        this.task_detail = r5;
        this.task_attenuation = r6;
        this.big_emoji_rewards = Internal.immutableCopyOf("big_emoji_rewards", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LevelSignTaskDetail) == true) goto L8;
        return false;
    L8:
        LevelSignTaskDetail r6 = (LevelSignTaskDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L23;
        if (Internal.equals(this.image, r6.image) == false) goto L23;
        if (Internal.equals(this.task_simple, r6.task_simple) == false) goto L23;
        if (Internal.equals(this.task_detail, r6.task_detail) == false) goto L23;
        if (Internal.equals(this.task_attenuation, r6.task_attenuation) == false) goto L23;
        if (this.big_emoji_rewards.equals(r6.big_emoji_rewards) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.image;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.task_simple;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.task_detail;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.task_attenuation;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.big_emoji_rewards.hashCode();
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
        r0.level = this.level.intValue();
        r0.image = this.image;
        r0.task_simple = this.task_simple;
        r0.task_detail = this.task_detail;
        r0.task_attenuation = this.task_attenuation;
        r0.big_emoji_rewards = Internal.copyOf(this.big_emoji_rewards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
