package net.ihago.money.api.accumulate;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NewRewardNotify extends AndroidMessage<NewRewardNotify, Builder> {
    public static final ProtoAdapter<NewRewardNotify> ADAPTER = null;
    public static final Parcelable.Creator<NewRewardNotify> CREATOR = null;
    public static final Integer DEFAULT_DAYS = null;
    public static final Integer DEFAULT_REWARD_ID = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> excluded_channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer reward_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String url;

    public static final class Builder extends Message.Builder<NewRewardNotify, Builder> {
        public int days;
        public List<String> excluded_channels;
        public int reward_id;
        public long uid;
        public String url;

        public Builder() {
            this.excluded_channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewRewardNotify build() {
            return new NewRewardNotify(Long.valueOf(this.uid), Integer.valueOf(this.reward_id), Integer.valueOf(this.days), this.url, this.excluded_channels, super.buildUnknownFields());
        }

        public Builder days(Integer r1) {
            this.days = r1.intValue();
            return this;
        }

        public Builder excluded_channels(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.excluded_channels = r1;
            return this;
        }

        public Builder reward_id(Integer r1) {
            this.reward_id = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NewRewardNotify> r0 = ProtoAdapter.newMessageAdapter(NewRewardNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_REWARD_ID = 0;
        DEFAULT_DAYS = 0;
    }

    public NewRewardNotify(Long r8, Integer r9, Integer r10, String r11, List<String> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NewRewardNotify(Long r2, Integer r3, Integer r4, String r5, List<String> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.reward_id = r3;
        this.days = r4;
        this.url = r5;
        this.excluded_channels = Internal.immutableCopyOf("excluded_channels", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewRewardNotify) == true) goto L8;
        return false;
    L8:
        NewRewardNotify r6 = (NewRewardNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.reward_id, r6.reward_id) == false) goto L21;
        if (Internal.equals(this.days, r6.days) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (this.excluded_channels.equals(r6.excluded_channels) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.reward_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.days;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.excluded_channels.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.reward_id = this.reward_id.intValue();
        r0.days = this.days.intValue();
        r0.url = this.url;
        r0.excluded_channels = Internal.copyOf(this.excluded_channels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
