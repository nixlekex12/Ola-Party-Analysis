package ikxd.task;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TaskUri extends Enum<TaskUri> implements WireEnum {
    private static final /* synthetic */ TaskUri[] $VALUES = null;
    public static final ProtoAdapter<TaskUri> ADAPTER = null;
    public static final TaskUri UNRECOGNIZED = null;
    public static final TaskUri kUriTaskGetIconFrameConfigReq = null;
    public static final TaskUri kUriTaskGetIconFrameConfigRes = null;
    public static final TaskUri kUriTaskGetIconFrameNotify = null;
    public static final TaskUri kUriTaskGetIconFrameReq = null;
    public static final TaskUri kUriTaskGetIconFrameRes = null;
    public static final TaskUri kUriTaskGetImTitleReq = null;
    public static final TaskUri kUriTaskGetImTitleRes = null;
    public static final TaskUri kUriTaskGetLatestIconFrameConfReq = null;
    public static final TaskUri kUriTaskGetLatestIconFrameConfRes = null;
    public static final TaskUri kUriTaskGetPageTitleReq = null;
    public static final TaskUri kUriTaskGetPageTitleRes = null;
    public static final TaskUri kUriTaskGetTitleNotify = null;
    public static final TaskUri kUriTaskReportTitleTaskReq = null;
    public static final TaskUri kUriTaskReportTitleTaskRes = null;
    public static final TaskUri kUriTaskUriNone = null;
    private final int value;

    static {
        TaskUri r0 = new TaskUri("kUriTaskUriNone", 0, 0);
        kUriTaskUriNone = r0;
        TaskUri r1 = new TaskUri("kUriTaskReportTitleTaskReq", 1, 1);
        kUriTaskReportTitleTaskReq = r1;
        TaskUri r3 = new TaskUri("kUriTaskReportTitleTaskRes", 2, 2);
        kUriTaskReportTitleTaskRes = r3;
        TaskUri r5 = new TaskUri("kUriTaskGetTitleNotify", 3, 3);
        kUriTaskGetTitleNotify = r5;
        TaskUri r7 = new TaskUri("kUriTaskGetImTitleReq", 4, 4);
        kUriTaskGetImTitleReq = r7;
        TaskUri r9 = new TaskUri("kUriTaskGetImTitleRes", 5, 5);
        kUriTaskGetImTitleRes = r9;
        TaskUri r11 = new TaskUri("kUriTaskGetPageTitleReq", 6, 6);
        kUriTaskGetPageTitleReq = r11;
        TaskUri r13 = new TaskUri("kUriTaskGetPageTitleRes", 7, 7);
        kUriTaskGetPageTitleRes = r13;
        TaskUri r15 = new TaskUri("kUriTaskGetIconFrameReq", 8, 8);
        kUriTaskGetIconFrameReq = r15;
        TaskUri r14 = new TaskUri("kUriTaskGetIconFrameRes", 9, 9);
        kUriTaskGetIconFrameRes = r14;
        TaskUri r12 = new TaskUri("kUriTaskGetIconFrameNotify", 10, 10);
        kUriTaskGetIconFrameNotify = r12;
        TaskUri r10 = new TaskUri("kUriTaskGetIconFrameConfigReq", 11, 11);
        kUriTaskGetIconFrameConfigReq = r10;
        TaskUri r8 = new TaskUri("kUriTaskGetIconFrameConfigRes", 12, 12);
        kUriTaskGetIconFrameConfigRes = r8;
        TaskUri r6 = new TaskUri("kUriTaskGetLatestIconFrameConfReq", 13, 13);
        kUriTaskGetLatestIconFrameConfReq = r6;
        TaskUri r4 = new TaskUri("kUriTaskGetLatestIconFrameConfRes", 14, 14);
        kUriTaskGetLatestIconFrameConfRes = r4;
        TaskUri r2 = new TaskUri("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r2;
        $VALUES = new TaskUri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskUri.class);
    }

    private TaskUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskUri fromValue(int r0) {
        switch(r0) {
            case 0: goto L34;
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L26;
            case 5: goto L24;
            case 6: goto L22;
            case 7: goto L20;
            case 8: goto L18;
            case 9: goto L16;
            case 10: goto L14;
            case 11: goto L12;
            case 12: goto L10;
            case 13: goto L8;
            case 14: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kUriTaskGetLatestIconFrameConfRes;
    L8:
        return kUriTaskGetLatestIconFrameConfReq;
    L10:
        return kUriTaskGetIconFrameConfigRes;
    L12:
        return kUriTaskGetIconFrameConfigReq;
    L14:
        return kUriTaskGetIconFrameNotify;
    L16:
        return kUriTaskGetIconFrameRes;
    L18:
        return kUriTaskGetIconFrameReq;
    L20:
        return kUriTaskGetPageTitleRes;
    L22:
        return kUriTaskGetPageTitleReq;
    L24:
        return kUriTaskGetImTitleRes;
    L26:
        return kUriTaskGetImTitleReq;
    L28:
        return kUriTaskGetTitleNotify;
    L30:
        return kUriTaskReportTitleTaskRes;
    L32:
        return kUriTaskReportTitleTaskReq;
    L34:
        return kUriTaskUriNone;
    }

    public static TaskUri valueOf(String r1) {
        return (TaskUri) Enum.valueOf(TaskUri.class, r1);
    }

    public static TaskUri[] values() {
        return (TaskUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
