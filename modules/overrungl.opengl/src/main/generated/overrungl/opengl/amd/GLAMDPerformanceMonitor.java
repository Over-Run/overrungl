// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_performance_monitor`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDPerformanceMonitor {
    public static final int GL_COUNTER_TYPE_AMD = 0x8BC0;
    public static final int GL_COUNTER_RANGE_AMD = 0x8BC1;
    public static final int GL_UNSIGNED_INT64_AMD = 0x8BC2;
    public static final int GL_PERCENTAGE_AMD = 0x8BC3;
    public static final int GL_PERFMON_RESULT_AVAILABLE_AMD = 0x8BC4;
    public static final int GL_PERFMON_RESULT_SIZE_AMD = 0x8BC5;
    public static final int GL_PERFMON_RESULT_AMD = 0x8BC6;

    @FFMDefinition("void glGetPerfMonitorGroupsAMD(GLint* numGroups, GLsizei groupsSize, GLuint* groups)")
    void GetPerfMonitorGroupsAMD(@FFMNullable MemorySegment numGroups, int groupsSize, @FFMNullable MemorySegment groups);

    @FFMDefinition("void glGetPerfMonitorCountersAMD(GLuint group, GLint* numCounters, GLint* maxActiveCounters, GLsizei counterSize, GLuint* counters)")
    void GetPerfMonitorCountersAMD(int group, @FFMNullable MemorySegment numCounters, @FFMNullable MemorySegment maxActiveCounters, int counterSize, @FFMNullable MemorySegment counters);

    @FFMDefinition("void glGetPerfMonitorGroupStringAMD(GLuint group, GLsizei bufSize, GLsizei* length, GLchar* groupString)")
    void GetPerfMonitorGroupStringAMD(int group, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment groupString);

    @FFMDefinition("void glGetPerfMonitorCounterStringAMD(GLuint group, GLuint counter, GLsizei bufSize, GLsizei* length, GLchar* counterString)")
    void GetPerfMonitorCounterStringAMD(int group, int counter, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment counterString);

    @FFMDefinition("void glGetPerfMonitorCounterInfoAMD(GLuint group, GLuint counter, GLenum pname, void* data)")
    void GetPerfMonitorCounterInfoAMD(int group, int counter, int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGenPerfMonitorsAMD(GLsizei n, GLuint* monitors)")
    void GenPerfMonitorsAMD(int n, @FFMNullable MemorySegment monitors);

    @FFMDefinition("void glDeletePerfMonitorsAMD(GLsizei n, GLuint* monitors)")
    void DeletePerfMonitorsAMD(int n, @FFMNullable MemorySegment monitors);

    @FFMDefinition("void glSelectPerfMonitorCountersAMD(GLuint monitor, GLboolean enable, GLuint group, GLint numCounters, GLuint* counterList)")
    void SelectPerfMonitorCountersAMD(int monitor, boolean enable, int group, int numCounters, @FFMNullable MemorySegment counterList);

    @FFMDefinition("void glBeginPerfMonitorAMD(GLuint monitor)")
    void BeginPerfMonitorAMD(int monitor);

    @FFMDefinition("void glEndPerfMonitorAMD(GLuint monitor)")
    void EndPerfMonitorAMD(int monitor);

    @FFMDefinition("void glGetPerfMonitorCounterDataAMD(GLuint monitor, GLenum pname, GLsizei dataSize, GLuint* data, GLint* bytesWritten)")
    void GetPerfMonitorCounterDataAMD(int monitor, int pname, int dataSize, @FFMNullable MemorySegment data, @FFMNullable MemorySegment bytesWritten);

}
