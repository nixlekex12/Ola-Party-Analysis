package net.ihago.ktv.srv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopNotify extends AndroidMessage<PopNotify, Builder> {
    public static final ProtoAdapter<PopNotify> ADAPTER = null;
    public static final Parcelable.Creator<PopNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.LevelDownMsg#ADAPTER", tag = 14)
    public final LevelDownMsg level_down_msg;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.LevelUpMsg#ADAPTER", tag = 13)
    public final LevelUpMsg level_up_msg;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.SingBeginMsg#ADAPTER", tag = 15)
    public final SingBeginMsg sing_begin_msg;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.SingEndMsg#ADAPTER", tag = 12)
    public final SingEndMsg sing_over_msg;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.StageChangeMsg#ADAPTER", tag = 10)
    public final StageChangeMsg stage_change_msg;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.StageUpMsg#ADAPTER", tag = 11)
    public final StageUpMsg stage_up_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<PopNotify, Builder> {
        public String cid;
        public Header header;
        public LevelDownMsg level_down_msg;
        public LevelUpMsg level_up_msg;
        public SingBeginMsg sing_begin_msg;
        public SingEndMsg sing_over_msg;
        public StageChangeMsg stage_change_msg;
        public StageUpMsg stage_up_msg;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopNotify build() {
            return new PopNotify(this.header, this.uris, this.cid, this.stage_change_msg, this.stage_up_msg, this.sing_over_msg, this.level_up_msg, this.level_down_msg, this.sing_begin_msg, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder level_down_msg(LevelDownMsg r1) {
            this.level_down_msg = r1;
            return this;
        }

        public Builder level_up_msg(LevelUpMsg r1) {
            this.level_up_msg = r1;
            return this;
        }

        public Builder sing_begin_msg(SingBeginMsg r1) {
            this.sing_begin_msg = r1;
            return this;
        }

        public Builder sing_over_msg(SingEndMsg r1) {
            this.sing_over_msg = r1;
            return this;
        }

        public Builder stage_change_msg(StageChangeMsg r1) {
            this.stage_change_msg = r1;
            return this;
        }

        public Builder stage_up_msg(StageUpMsg r1) {
            this.stage_up_msg = r1;
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PopNotify> r0 = ProtoAdapter.newMessageAdapter(PopNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PopNotify(Header r12, List<Integer> r13, String r14, StageChangeMsg r15, StageUpMsg r16, SingEndMsg r17, LevelUpMsg r18, LevelDownMsg r19, SingBeginMsg r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public PopNotify(Header r2, List<Integer> r3, String r4, StageChangeMsg r5, StageUpMsg r6, SingEndMsg r7, LevelUpMsg r8, LevelDownMsg r9, SingBeginMsg r10, ByteString r11) {
        super(ADAPTER, r11);
        this.header = r2;
        this.uris = Internal.immutableCopyOf("uris", r3);
        this.cid = r4;
        this.stage_change_msg = r5;
        this.stage_up_msg = r6;
        this.sing_over_msg = r7;
        this.level_up_msg = r8;
        this.level_down_msg = r9;
        this.sing_begin_msg = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopNotify) == true) goto L8;
        return false;
    L8:
        PopNotify r6 = (PopNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L29;
        if (this.uris.equals(r6.uris) == false) goto L29;
        if (Internal.equals(this.cid, r6.cid) == false) goto L29;
        if (Internal.equals(this.stage_change_msg, r6.stage_change_msg) == false) goto L29;
        if (Internal.equals(this.stage_up_msg, r6.stage_up_msg) == false) goto L29;
        if (Internal.equals(this.sing_over_msg, r6.sing_over_msg) == false) goto L29;
        if (Internal.equals(this.level_up_msg, r6.level_up_msg) == false) goto L29;
        if (Internal.equals(this.level_down_msg, r6.level_down_msg) == false) goto L29;
        if (Internal.equals(this.sing_begin_msg, r6.sing_begin_msg) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uris.hashCode()) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        StageChangeMsg r9 = this.stage_change_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        StageUpMsg r12 = this.stage_up_msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        SingEndMsg r15 = this.sing_over_msg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        LevelUpMsg r18 = this.level_up_msg;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        LevelDownMsg r21 = this.level_down_msg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        SingBeginMsg r24 = this.sing_begin_msg;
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
        r0.header = this.header;
        r0.uris = Internal.copyOf(this.uris);
        r0.cid = this.cid;
        r0.stage_change_msg = this.stage_change_msg;
        r0.stage_up_msg = this.stage_up_msg;
        r0.sing_over_msg = this.sing_over_msg;
        r0.level_up_msg = this.level_up_msg;
        r0.level_down_msg = this.level_down_msg;
        r0.sing_begin_msg = this.sing_begin_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
