package net.ihago.money.api.vote;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class VoteItem extends AndroidMessage<VoteItem, Builder> {
    public static final ProtoAdapter<VoteItem> ADAPTER = null;
    public static final Parcelable.Creator<VoteItem> CREATOR = null;
    public static final Long DEFAULT_LEFT_TS = null;
    public static final Integer DEFAULT_MODE = null;
    public static final Boolean DEFAULT_MULTI = null;
    public static final Long DEFAULT_NUM = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_STAT_WAY = null;
    public static final String DEFAULT_THEME = "";
    public static final String DEFAULT_VOTE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long left_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean multi;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long num;

    @WireField(adapter = "net.ihago.money.api.vote.OptionItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<OptionItem> option_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer stat_way;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String vote_id;

    public static final class Builder extends Message.Builder<VoteItem, Builder> {
        public long left_ts;
        public int mode;
        public boolean multi;
        public long num;
        public List<OptionItem> option_list;
        public int stat_way;
        public int status;
        public String theme;
        public String vote_id;

        public Builder() {
            this.option_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public VoteItem build() {
            return new VoteItem(this.vote_id, Integer.valueOf(this.mode), Integer.valueOf(this.stat_way), Boolean.valueOf(this.multi), Long.valueOf(this.left_ts), Integer.valueOf(this.status), this.theme, this.option_list, Long.valueOf(this.num), super.buildUnknownFields());
        }

        public Builder left_ts(Long r3) {
            this.left_ts = r3.longValue();
            return this;
        }

        public Builder mode(Integer r1) {
            this.mode = r1.intValue();
            return this;
        }

        public Builder multi(Boolean r1) {
            this.multi = r1.booleanValue();
            return this;
        }

        public Builder num(Long r3) {
            this.num = r3.longValue();
            return this;
        }

        public Builder option_list(List<OptionItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.option_list = r1;
            return this;
        }

        public Builder stat_way(Integer r1) {
            this.stat_way = r1.intValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder theme(String r1) {
            this.theme = r1;
            return this;
        }

        public Builder vote_id(String r1) {
            this.vote_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<VoteItem> r0 = ProtoAdapter.newMessageAdapter(VoteItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODE = 0;
        DEFAULT_STAT_WAY = 0;
        DEFAULT_MULTI = Boolean.FALSE;
        DEFAULT_LEFT_TS = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_NUM = 0L;
    }

    public VoteItem(String r12, Integer r13, Integer r14, Boolean r15, Long r16, Integer r17, String r18, List<OptionItem> r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public VoteItem(String r2, Integer r3, Integer r4, Boolean r5, Long r6, Integer r7, String r8, List<OptionItem> r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.vote_id = r2;
        this.mode = r3;
        this.stat_way = r4;
        this.multi = r5;
        this.left_ts = r6;
        this.status = r7;
        this.theme = r8;
        this.option_list = Internal.immutableCopyOf("option_list", r9);
        this.num = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VoteItem) == true) goto L8;
        return false;
    L8:
        VoteItem r6 = (VoteItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.vote_id, r6.vote_id) == false) goto L29;
        if (Internal.equals(this.mode, r6.mode) == false) goto L29;
        if (Internal.equals(this.stat_way, r6.stat_way) == false) goto L29;
        if (Internal.equals(this.multi, r6.multi) == false) goto L29;
        if (Internal.equals(this.left_ts, r6.left_ts) == false) goto L29;
        if (Internal.equals(this.status, r6.status) == false) goto L29;
        if (Internal.equals(this.theme, r6.theme) == false) goto L29;
        if (this.option_list.equals(r6.option_list) == false) goto L29;
        if (Internal.equals(this.num, r6.num) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.vote_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.mode;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.stat_way;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.multi;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.left_ts;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.status;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.theme;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.option_list.hashCode()) * 37;
        Long r24 = this.num;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.vote_id = this.vote_id;
        r0.mode = this.mode.intValue();
        r0.stat_way = this.stat_way.intValue();
        r0.multi = this.multi.booleanValue();
        r0.left_ts = this.left_ts.longValue();
        r0.status = this.status.intValue();
        r0.theme = this.theme;
        r0.option_list = Internal.copyOf(this.option_list);
        r0.num = this.num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
