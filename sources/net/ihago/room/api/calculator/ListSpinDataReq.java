package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListSpinDataReq extends AndroidMessage<ListSpinDataReq, Builder> {
    public static final ProtoAdapter<ListSpinDataReq> ADAPTER = null;
    public static final Parcelable.Creator<ListSpinDataReq> CREATOR = null;
    public static final String DEFAULT_BEGIN_TIME = "";
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_END_TIME = "";
    public static final Long DEFAULT_FIX_VID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String begin_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long fix_vid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 5)
    public final List<Integer> game_id;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    public static final class Builder extends Message.Builder<ListSpinDataReq, Builder> {
        public String begin_time;
        public String cid;
        public String end_time;
        public long fix_vid;
        public List<Integer> game_id;
        public Page page;

        public Builder() {
            this.game_id = Internal.newMutableList();
        }

        public Builder begin_time(String r1) {
            this.begin_time = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListSpinDataReq build() {
            return new ListSpinDataReq(this.page, this.cid, this.begin_time, this.end_time, this.game_id, Long.valueOf(this.fix_vid), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder end_time(String r1) {
            this.end_time = r1;
            return this;
        }

        public Builder fix_vid(Long r3) {
            this.fix_vid = r3.longValue();
            return this;
        }

        public Builder game_id(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_id = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListSpinDataReq> r0 = ProtoAdapter.newMessageAdapter(ListSpinDataReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FIX_VID = 0L;
    }

    public ListSpinDataReq(Page r9, String r10, String r11, String r12, List<Integer> r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ListSpinDataReq(Page r2, String r3, String r4, String r5, List<Integer> r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.page = r2;
        this.cid = r3;
        this.begin_time = r4;
        this.end_time = r5;
        this.game_id = Internal.immutableCopyOf("game_id", r6);
        this.fix_vid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListSpinDataReq) == true) goto L8;
        return false;
    L8:
        ListSpinDataReq r6 = (ListSpinDataReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.begin_time, r6.begin_time) == false) goto L23;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L23;
        if (this.game_id.equals(r6.game_id) == false) goto L23;
        if (Internal.equals(this.fix_vid, r6.fix_vid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.begin_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.end_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.game_id.hashCode()) * 37;
        Long r15 = this.fix_vid;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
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
        r0.page = this.page;
        r0.cid = this.cid;
        r0.begin_time = this.begin_time;
        r0.end_time = this.end_time;
        r0.game_id = Internal.copyOf(this.game_id);
        r0.fix_vid = this.fix_vid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
