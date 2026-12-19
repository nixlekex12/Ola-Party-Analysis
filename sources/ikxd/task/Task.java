package ikxd.task;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Task extends AndroidMessage<Task, Builder> {
    public static final ProtoAdapter<Task> ADAPTER = null;
    public static final Parcelable.Creator<Task> CREATOR = null;
    public static final TaskUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.task.GetIconFrameConfigReq#ADAPTER", tag = 13)
    public final GetIconFrameConfigReq get_icon_frame_config_req;

    @WireField(adapter = "ikxd.task.GetIconFrameConfigRes#ADAPTER", tag = 14)
    public final GetIconFrameConfigRes get_icon_frame_config_res;

    @WireField(adapter = "ikxd.task.GetIconFrameNotify#ADAPTER", tag = 12)
    public final GetIconFrameNotify get_icon_frame_notify;

    @WireField(adapter = "ikxd.task.GetIconFrameReq#ADAPTER", tag = 10)
    public final GetIconFrameReq get_icon_frame_req;

    @WireField(adapter = "ikxd.task.GetIconFrameRes#ADAPTER", tag = 11)
    public final GetIconFrameRes get_icon_frame_res;

    @WireField(adapter = "ikxd.task.GetImTitleReq#ADAPTER", tag = 6)
    public final GetImTitleReq get_im_title_req;

    @WireField(adapter = "ikxd.task.GetImTitleRes#ADAPTER", tag = 7)
    public final GetImTitleRes get_im_title_res;

    @WireField(adapter = "ikxd.task.GetLatestIconFrameConfReq#ADAPTER", tag = 15)
    public final GetLatestIconFrameConfReq get_latest_icon_frame_req;

    @WireField(adapter = "ikxd.task.GetLatestIconFrameConfRes#ADAPTER", tag = 16)
    public final GetLatestIconFrameConfRes get_latest_icon_frame_res;

    @WireField(adapter = "ikxd.task.GetPageTitleReq#ADAPTER", tag = 8)
    public final GetPageTitleReq get_page_title_req;

    @WireField(adapter = "ikxd.task.GetPageTitleRes#ADAPTER", tag = 9)
    public final GetPageTitleRes get_page_title_res;

    @WireField(adapter = "ikxd.task.GetTitleNotify#ADAPTER", tag = 5)
    public final GetTitleNotify get_title_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.task.ReportTitleTaskReq#ADAPTER", tag = 3)
    public final ReportTitleTaskReq report_title_task_req;

    @WireField(adapter = "ikxd.task.ReportTitleTaskRes#ADAPTER", tag = 4)
    public final ReportTitleTaskRes report_title_task_res;

    @WireField(adapter = "ikxd.task.TaskUri#ADAPTER", tag = 2)
    public final TaskUri uri;

    public static final class Builder extends Message.Builder<Task, Builder> {
        private int _uri_value;
        public GetIconFrameConfigReq get_icon_frame_config_req;
        public GetIconFrameConfigRes get_icon_frame_config_res;
        public GetIconFrameNotify get_icon_frame_notify;
        public GetIconFrameReq get_icon_frame_req;
        public GetIconFrameRes get_icon_frame_res;
        public GetImTitleReq get_im_title_req;
        public GetImTitleRes get_im_title_res;
        public GetLatestIconFrameConfReq get_latest_icon_frame_req;
        public GetLatestIconFrameConfRes get_latest_icon_frame_res;
        public GetPageTitleReq get_page_title_req;
        public GetPageTitleRes get_page_title_res;
        public GetTitleNotify get_title_notify;
        public Header header;
        public ReportTitleTaskReq report_title_task_req;
        public ReportTitleTaskRes report_title_task_res;
        public TaskUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._uri_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Task build() {
            return new Task(this, super.buildUnknownFields());
        }

        public Builder get_icon_frame_config_req(GetIconFrameConfigReq r1) {
            this.get_icon_frame_config_req = r1;
            return this;
        }

        public Builder get_icon_frame_config_res(GetIconFrameConfigRes r1) {
            this.get_icon_frame_config_res = r1;
            return this;
        }

        public Builder get_icon_frame_notify(GetIconFrameNotify r1) {
            this.get_icon_frame_notify = r1;
            return this;
        }

        public Builder get_icon_frame_req(GetIconFrameReq r1) {
            this.get_icon_frame_req = r1;
            return this;
        }

        public Builder get_icon_frame_res(GetIconFrameRes r1) {
            this.get_icon_frame_res = r1;
            return this;
        }

        public Builder get_im_title_req(GetImTitleReq r1) {
            this.get_im_title_req = r1;
            return this;
        }

        public Builder get_im_title_res(GetImTitleRes r1) {
            this.get_im_title_res = r1;
            return this;
        }

        public Builder get_latest_icon_frame_req(GetLatestIconFrameConfReq r1) {
            this.get_latest_icon_frame_req = r1;
            return this;
        }

        public Builder get_latest_icon_frame_res(GetLatestIconFrameConfRes r1) {
            this.get_latest_icon_frame_res = r1;
            return this;
        }

        public Builder get_page_title_req(GetPageTitleReq r1) {
            this.get_page_title_req = r1;
            return this;
        }

        public Builder get_page_title_res(GetPageTitleRes r1) {
            this.get_page_title_res = r1;
            return this;
        }

        public Builder get_title_notify(GetTitleNotify r1) {
            this.get_title_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder report_title_task_req(ReportTitleTaskReq r1) {
            this.report_title_task_req = r1;
            return this;
        }

        public Builder report_title_task_res(ReportTitleTaskRes r1) {
            this.report_title_task_res = r1;
            return this;
        }

        public Builder uri(TaskUri r2) {
            this.uri = r2;
            if (r2 == TaskUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<Task> r0 = ProtoAdapter.newMessageAdapter(Task.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = TaskUri.kUriTaskUriNone;
    }

    public Task(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this._uri_value = DEFAULT_URI.getValue();
        this.header = r2.header;
        this.uri = r2.uri;
        this._uri_value = Builder.access$000(r2);
        this.report_title_task_req = r2.report_title_task_req;
        this.report_title_task_res = r2.report_title_task_res;
        this.get_title_notify = r2.get_title_notify;
        this.get_im_title_req = r2.get_im_title_req;
        this.get_im_title_res = r2.get_im_title_res;
        this.get_page_title_req = r2.get_page_title_req;
        this.get_page_title_res = r2.get_page_title_res;
        this.get_icon_frame_req = r2.get_icon_frame_req;
        this.get_icon_frame_res = r2.get_icon_frame_res;
        this.get_icon_frame_notify = r2.get_icon_frame_notify;
        this.get_icon_frame_config_req = r2.get_icon_frame_config_req;
        this.get_icon_frame_config_res = r2.get_icon_frame_config_res;
        this.get_latest_icon_frame_req = r2.get_latest_icon_frame_req;
        this.get_latest_icon_frame_res = r2.get_latest_icon_frame_res;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Task) == true) goto L8;
        return false;
    L8:
        Task r6 = (Task) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L45;
        if (Internal.equals(this.uri, r6.uri) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L45;
        if (Internal.equals(this.report_title_task_req, r6.report_title_task_req) == false) goto L45;
        if (Internal.equals(this.report_title_task_res, r6.report_title_task_res) == false) goto L45;
        if (Internal.equals(this.get_title_notify, r6.get_title_notify) == false) goto L45;
        if (Internal.equals(this.get_im_title_req, r6.get_im_title_req) == false) goto L45;
        if (Internal.equals(this.get_im_title_res, r6.get_im_title_res) == false) goto L45;
        if (Internal.equals(this.get_page_title_req, r6.get_page_title_req) == false) goto L45;
        if (Internal.equals(this.get_page_title_res, r6.get_page_title_res) == false) goto L45;
        if (Internal.equals(this.get_icon_frame_req, r6.get_icon_frame_req) == false) goto L45;
        if (Internal.equals(this.get_icon_frame_res, r6.get_icon_frame_res) == false) goto L45;
        if (Internal.equals(this.get_icon_frame_notify, r6.get_icon_frame_notify) == false) goto L45;
        if (Internal.equals(this.get_icon_frame_config_req, r6.get_icon_frame_config_req) == false) goto L45;
        if (Internal.equals(this.get_icon_frame_config_res, r6.get_icon_frame_config_res) == false) goto L45;
        if (Internal.equals(this.get_latest_icon_frame_req, r6.get_latest_icon_frame_req) == false) goto L45;
        if (Internal.equals(this.get_latest_icon_frame_res, r6.get_latest_icon_frame_res) == false) goto L45;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        TaskUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        ReportTitleTaskReq r9 = this.report_title_task_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ReportTitleTaskRes r12 = this.report_title_task_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GetTitleNotify r15 = this.get_title_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        GetImTitleReq r18 = this.get_im_title_req;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        GetImTitleRes r21 = this.get_im_title_res;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        GetPageTitleReq r24 = this.get_page_title_req;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        GetPageTitleRes r27 = this.get_page_title_res;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        GetIconFrameReq r30 = this.get_icon_frame_req;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        GetIconFrameRes r33 = this.get_icon_frame_res;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        GetIconFrameNotify r36 = this.get_icon_frame_notify;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        GetIconFrameConfigReq r39 = this.get_icon_frame_config_req;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        GetIconFrameConfigRes r42 = this.get_icon_frame_config_res;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        GetLatestIconFrameConfReq r45 = this.get_latest_icon_frame_req;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        GetLatestIconFrameConfRes r48 = this.get_latest_icon_frame_res;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L69:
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.report_title_task_req = this.report_title_task_req;
        r0.report_title_task_res = this.report_title_task_res;
        r0.get_title_notify = this.get_title_notify;
        r0.get_im_title_req = this.get_im_title_req;
        r0.get_im_title_res = this.get_im_title_res;
        r0.get_page_title_req = this.get_page_title_req;
        r0.get_page_title_res = this.get_page_title_res;
        r0.get_icon_frame_req = this.get_icon_frame_req;
        r0.get_icon_frame_res = this.get_icon_frame_res;
        r0.get_icon_frame_notify = this.get_icon_frame_notify;
        r0.get_icon_frame_config_req = this.get_icon_frame_config_req;
        r0.get_icon_frame_config_res = this.get_icon_frame_config_res;
        r0.get_latest_icon_frame_req = this.get_latest_icon_frame_req;
        r0.get_latest_icon_frame_res = this.get_latest_icon_frame_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
