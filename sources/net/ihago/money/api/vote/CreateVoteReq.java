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
public final class CreateVoteReq extends AndroidMessage<CreateVoteReq, Builder> {
    public static final ProtoAdapter<CreateVoteReq> ADAPTER = null;
    public static final Parcelable.Creator<CreateVoteReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_VIDEO = null;
    public static final Integer DEFAULT_MODE = null;
    public static final Boolean DEFAULT_MULTI = null;
    public static final Integer DEFAULT_STAT_WAY = null;
    public static final String DEFAULT_THEME = "";
    public static final Long DEFAULT_VOTE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean is_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean multi;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer stat_way;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> text_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public final List<Long> uid_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long vote_time;

    public static final class Builder extends Message.Builder<CreateVoteReq, Builder> {
        public String cid;
        public boolean is_video;
        public int mode;
        public boolean multi;
        public int stat_way;
        public List<String> text_list;
        public String theme;
        public List<Long> uid_list;
        public long vote_time;

        public Builder() {
            this.text_list = Internal.newMutableList();
            this.uid_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateVoteReq build() {
            return new CreateVoteReq(this.cid, Integer.valueOf(this.mode), Integer.valueOf(this.stat_way), Boolean.valueOf(this.multi), Long.valueOf(this.vote_time), this.theme, this.text_list, this.uid_list, Boolean.valueOf(this.is_video), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_video(Boolean r1) {
            this.is_video = r1.booleanValue();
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

        public Builder stat_way(Integer r1) {
            this.stat_way = r1.intValue();
            return this;
        }

        public Builder text_list(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.text_list = r1;
            return this;
        }

        public Builder theme(String r1) {
            this.theme = r1;
            return this;
        }

        public Builder uid_list(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uid_list = r1;
            return this;
        }

        public Builder vote_time(Long r3) {
            this.vote_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CreateVoteReq> r0 = ProtoAdapter.newMessageAdapter(CreateVoteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODE = 0;
        DEFAULT_STAT_WAY = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_MULTI = r1;
        DEFAULT_VOTE_TIME = 0L;
        DEFAULT_IS_VIDEO = r1;
    }

    public CreateVoteReq(String r12, Integer r13, Integer r14, Boolean r15, Long r16, String r17, List<String> r18, List<Long> r19, Boolean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public CreateVoteReq(String r2, Integer r3, Integer r4, Boolean r5, Long r6, String r7, List<String> r8, List<Long> r9, Boolean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.cid = r2;
        this.mode = r3;
        this.stat_way = r4;
        this.multi = r5;
        this.vote_time = r6;
        this.theme = r7;
        this.text_list = Internal.immutableCopyOf("text_list", r8);
        this.uid_list = Internal.immutableCopyOf("uid_list", r9);
        this.is_video = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateVoteReq) == true) goto L8;
        return false;
    L8:
        CreateVoteReq r6 = (CreateVoteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L29;
        if (Internal.equals(this.mode, r6.mode) == false) goto L29;
        if (Internal.equals(this.stat_way, r6.stat_way) == false) goto L29;
        if (Internal.equals(this.multi, r6.multi) == false) goto L29;
        if (Internal.equals(this.vote_time, r6.vote_time) == false) goto L29;
        if (Internal.equals(this.theme, r6.theme) == false) goto L29;
        if (this.text_list.equals(r6.text_list) == false) goto L29;
        if (this.uid_list.equals(r6.uid_list) == false) goto L29;
        if (Internal.equals(this.is_video, r6.is_video) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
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
        Long r15 = this.vote_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.theme;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((((r17 + r19) * 37) + this.text_list.hashCode()) * 37) + this.uid_list.hashCode()) * 37;
        Boolean r21 = this.is_video;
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
        r0.cid = this.cid;
        r0.mode = this.mode.intValue();
        r0.stat_way = this.stat_way.intValue();
        r0.multi = this.multi.booleanValue();
        r0.vote_time = this.vote_time.longValue();
        r0.theme = this.theme;
        r0.text_list = Internal.copyOf(this.text_list);
        r0.uid_list = Internal.copyOf(this.uid_list);
        r0.is_video = this.is_video.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
