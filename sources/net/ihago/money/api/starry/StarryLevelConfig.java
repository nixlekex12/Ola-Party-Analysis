package net.ihago.money.api.starry;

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
public final class StarryLevelConfig extends AndroidMessage<StarryLevelConfig, Builder> {
    public static final ProtoAdapter<StarryLevelConfig> ADAPTER = null;
    public static final Parcelable.Creator<StarryLevelConfig> CREATOR = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final String DEFAULT_LEVEL_SHOW = "";
    public static final String DEFAULT_NICK_ICON_URL = "";
    public static final Long DEFAULT_STARRY_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String level_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String nick_icon_url;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Reward> rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long starry_total;

    public static final class Builder extends Message.Builder<StarryLevelConfig, Builder> {
        public long level;
        public String level_show;
        public String nick_icon_url;
        public List<Reward> rewards;
        public long starry_total;

        public Builder() {
            this.rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StarryLevelConfig build() {
            return new StarryLevelConfig(Long.valueOf(this.level), Long.valueOf(this.starry_total), this.rewards, this.level_show, this.nick_icon_url, super.buildUnknownFields());
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder level_show(String r1) {
            this.level_show = r1;
            return this;
        }

        public Builder nick_icon_url(String r1) {
            this.nick_icon_url = r1;
            return this;
        }

        public Builder rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }

        public Builder starry_total(Long r3) {
            this.starry_total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StarryLevelConfig> r0 = ProtoAdapter.newMessageAdapter(StarryLevelConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
        DEFAULT_STARRY_TOTAL = 0L;
    }

    public StarryLevelConfig(Long r8, Long r9, List<Reward> r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public StarryLevelConfig(Long r2, Long r3, List<Reward> r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.level = r2;
        this.starry_total = r3;
        this.rewards = Internal.immutableCopyOf("rewards", r4);
        this.level_show = r5;
        this.nick_icon_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StarryLevelConfig) == true) goto L8;
        return false;
    L8:
        StarryLevelConfig r6 = (StarryLevelConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L21;
        if (Internal.equals(this.starry_total, r6.starry_total) == false) goto L21;
        if (this.rewards.equals(r6.rewards) == false) goto L21;
        if (Internal.equals(this.level_show, r6.level_show) == false) goto L21;
        if (Internal.equals(this.nick_icon_url, r6.nick_icon_url) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.starry_total;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.rewards.hashCode()) * 37;
        String r9 = this.level_show;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.nick_icon_url;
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
        r0.level = this.level.longValue();
        r0.starry_total = this.starry_total.longValue();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.level_show = this.level_show;
        r0.nick_icon_url = this.nick_icon_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
