// This file is auto-generated. DO NOT EDIT!
package overrungl.shaderc;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("shaderc_")
@NullMarked
public interface Shaderc {
    int shaderc_env_version_vulkan_1_0 = ((1 << 22));
    int shaderc_env_version_vulkan_1_1 = ((1 << 22) | (1 << 12));
    int shaderc_env_version_vulkan_1_2 = ((1 << 22) | (2 << 12));
    int shaderc_env_version_vulkan_1_3 = ((1 << 22) | (3 << 12));
    int shaderc_env_version_vulkan_1_4 = ((1 << 22) | (4 << 12));
    int shaderc_env_version_opengl_4_5 = 450;
    int shaderc_env_version_webgpu = 451;
    int shaderc_target_env_vulkan = 0;
    int shaderc_target_env_opengl = 1;
    int shaderc_target_env_opengl_compat = 2;
    int shaderc_target_env_webgpu = 3;
    int shaderc_target_env_default = 0;
    int shaderc_spirv_version_1_0 = 65536;
    int shaderc_spirv_version_1_1 = 65792;
    int shaderc_spirv_version_1_2 = 66048;
    int shaderc_spirv_version_1_3 = 66304;
    int shaderc_spirv_version_1_4 = 66560;
    int shaderc_spirv_version_1_5 = 66816;
    int shaderc_spirv_version_1_6 = 67072;
    int shaderc_compilation_status_success = 0;
    int shaderc_compilation_status_invalid_stage = 1;
    int shaderc_compilation_status_compilation_error = 2;
    int shaderc_compilation_status_internal_error = 3;
    int shaderc_compilation_status_null_result_object = 4;
    int shaderc_compilation_status_invalid_assembly = 5;
    int shaderc_compilation_status_validation_error = 6;
    int shaderc_compilation_status_transformation_error = 7;
    int shaderc_compilation_status_configuration_error = 8;
    int shaderc_source_language_glsl = 0;
    int shaderc_source_language_hlsl = 1;
    int shaderc_vertex_shader = 0;
    int shaderc_fragment_shader = 1;
    int shaderc_compute_shader = 2;
    int shaderc_geometry_shader = 3;
    int shaderc_tess_control_shader = 4;
    int shaderc_tess_evaluation_shader = 5;
    int shaderc_glsl_vertex_shader = 0;
    int shaderc_glsl_fragment_shader = 1;
    int shaderc_glsl_compute_shader = 2;
    int shaderc_glsl_geometry_shader = 3;
    int shaderc_glsl_tess_control_shader = 4;
    int shaderc_glsl_tess_evaluation_shader = 5;
    int shaderc_glsl_infer_from_source = 6;
    int shaderc_glsl_default_vertex_shader = 7;
    int shaderc_glsl_default_fragment_shader = 8;
    int shaderc_glsl_default_compute_shader = 9;
    int shaderc_glsl_default_geometry_shader = 10;
    int shaderc_glsl_default_tess_control_shader = 11;
    int shaderc_glsl_default_tess_evaluation_shader = 12;
    int shaderc_spirv_assembly = 13;
    int shaderc_raygen_shader = 14;
    int shaderc_anyhit_shader = 15;
    int shaderc_closesthit_shader = 16;
    int shaderc_miss_shader = 17;
    int shaderc_intersection_shader = 18;
    int shaderc_callable_shader = 19;
    int shaderc_glsl_raygen_shader = 14;
    int shaderc_glsl_anyhit_shader = 15;
    int shaderc_glsl_closesthit_shader = 16;
    int shaderc_glsl_miss_shader = 17;
    int shaderc_glsl_intersection_shader = 18;
    int shaderc_glsl_callable_shader = 19;
    int shaderc_glsl_default_raygen_shader = 20;
    int shaderc_glsl_default_anyhit_shader = 21;
    int shaderc_glsl_default_closesthit_shader = 22;
    int shaderc_glsl_default_miss_shader = 23;
    int shaderc_glsl_default_intersection_shader = 24;
    int shaderc_glsl_default_callable_shader = 25;
    int shaderc_task_shader = 26;
    int shaderc_mesh_shader = 27;
    int shaderc_glsl_task_shader = 26;
    int shaderc_glsl_mesh_shader = 27;
    int shaderc_glsl_default_task_shader = 28;
    int shaderc_glsl_default_mesh_shader = 29;
    int shaderc_profile_none = 0;
    int shaderc_profile_core = 1;
    int shaderc_profile_compatibility = 2;
    int shaderc_profile_es = 3;
    int shaderc_optimization_level_zero = 0;
    int shaderc_optimization_level_size = 1;
    int shaderc_optimization_level_performance = 2;
    int shaderc_limit_max_lights = 0;
    int shaderc_limit_max_clip_planes = 1;
    int shaderc_limit_max_texture_units = 2;
    int shaderc_limit_max_texture_coords = 3;
    int shaderc_limit_max_vertex_attribs = 4;
    int shaderc_limit_max_vertex_uniform_components = 5;
    int shaderc_limit_max_varying_floats = 6;
    int shaderc_limit_max_vertex_texture_image_units = 7;
    int shaderc_limit_max_combined_texture_image_units = 8;
    int shaderc_limit_max_texture_image_units = 9;
    int shaderc_limit_max_fragment_uniform_components = 10;
    int shaderc_limit_max_draw_buffers = 11;
    int shaderc_limit_max_vertex_uniform_vectors = 12;
    int shaderc_limit_max_varying_vectors = 13;
    int shaderc_limit_max_fragment_uniform_vectors = 14;
    int shaderc_limit_max_vertex_output_vectors = 15;
    int shaderc_limit_max_fragment_input_vectors = 16;
    int shaderc_limit_min_program_texel_offset = 17;
    int shaderc_limit_max_program_texel_offset = 18;
    int shaderc_limit_max_clip_distances = 19;
    int shaderc_limit_max_compute_work_group_count_x = 20;
    int shaderc_limit_max_compute_work_group_count_y = 21;
    int shaderc_limit_max_compute_work_group_count_z = 22;
    int shaderc_limit_max_compute_work_group_size_x = 23;
    int shaderc_limit_max_compute_work_group_size_y = 24;
    int shaderc_limit_max_compute_work_group_size_z = 25;
    int shaderc_limit_max_compute_uniform_components = 26;
    int shaderc_limit_max_compute_texture_image_units = 27;
    int shaderc_limit_max_compute_image_uniforms = 28;
    int shaderc_limit_max_compute_atomic_counters = 29;
    int shaderc_limit_max_compute_atomic_counter_buffers = 30;
    int shaderc_limit_max_varying_components = 31;
    int shaderc_limit_max_vertex_output_components = 32;
    int shaderc_limit_max_geometry_input_components = 33;
    int shaderc_limit_max_geometry_output_components = 34;
    int shaderc_limit_max_fragment_input_components = 35;
    int shaderc_limit_max_image_units = 36;
    int shaderc_limit_max_combined_image_units_and_fragment_outputs = 37;
    int shaderc_limit_max_combined_shader_output_resources = 38;
    int shaderc_limit_max_image_samples = 39;
    int shaderc_limit_max_vertex_image_uniforms = 40;
    int shaderc_limit_max_tess_control_image_uniforms = 41;
    int shaderc_limit_max_tess_evaluation_image_uniforms = 42;
    int shaderc_limit_max_geometry_image_uniforms = 43;
    int shaderc_limit_max_fragment_image_uniforms = 44;
    int shaderc_limit_max_combined_image_uniforms = 45;
    int shaderc_limit_max_geometry_texture_image_units = 46;
    int shaderc_limit_max_geometry_output_vertices = 47;
    int shaderc_limit_max_geometry_total_output_components = 48;
    int shaderc_limit_max_geometry_uniform_components = 49;
    int shaderc_limit_max_geometry_varying_components = 50;
    int shaderc_limit_max_tess_control_input_components = 51;
    int shaderc_limit_max_tess_control_output_components = 52;
    int shaderc_limit_max_tess_control_texture_image_units = 53;
    int shaderc_limit_max_tess_control_uniform_components = 54;
    int shaderc_limit_max_tess_control_total_output_components = 55;
    int shaderc_limit_max_tess_evaluation_input_components = 56;
    int shaderc_limit_max_tess_evaluation_output_components = 57;
    int shaderc_limit_max_tess_evaluation_texture_image_units = 58;
    int shaderc_limit_max_tess_evaluation_uniform_components = 59;
    int shaderc_limit_max_tess_patch_components = 60;
    int shaderc_limit_max_patch_vertices = 61;
    int shaderc_limit_max_tess_gen_level = 62;
    int shaderc_limit_max_viewports = 63;
    int shaderc_limit_max_vertex_atomic_counters = 64;
    int shaderc_limit_max_tess_control_atomic_counters = 65;
    int shaderc_limit_max_tess_evaluation_atomic_counters = 66;
    int shaderc_limit_max_geometry_atomic_counters = 67;
    int shaderc_limit_max_fragment_atomic_counters = 68;
    int shaderc_limit_max_combined_atomic_counters = 69;
    int shaderc_limit_max_atomic_counter_bindings = 70;
    int shaderc_limit_max_vertex_atomic_counter_buffers = 71;
    int shaderc_limit_max_tess_control_atomic_counter_buffers = 72;
    int shaderc_limit_max_tess_evaluation_atomic_counter_buffers = 73;
    int shaderc_limit_max_geometry_atomic_counter_buffers = 74;
    int shaderc_limit_max_fragment_atomic_counter_buffers = 75;
    int shaderc_limit_max_combined_atomic_counter_buffers = 76;
    int shaderc_limit_max_atomic_counter_buffer_size = 77;
    int shaderc_limit_max_transform_feedback_buffers = 78;
    int shaderc_limit_max_transform_feedback_interleaved_components = 79;
    int shaderc_limit_max_cull_distances = 80;
    int shaderc_limit_max_combined_clip_and_cull_distances = 81;
    int shaderc_limit_max_samples = 82;
    int shaderc_limit_max_mesh_output_vertices_nv = 83;
    int shaderc_limit_max_mesh_output_primitives_nv = 84;
    int shaderc_limit_max_mesh_work_group_size_x_nv = 85;
    int shaderc_limit_max_mesh_work_group_size_y_nv = 86;
    int shaderc_limit_max_mesh_work_group_size_z_nv = 87;
    int shaderc_limit_max_task_work_group_size_x_nv = 88;
    int shaderc_limit_max_task_work_group_size_y_nv = 89;
    int shaderc_limit_max_task_work_group_size_z_nv = 90;
    int shaderc_limit_max_mesh_view_count_nv = 91;
    int shaderc_limit_max_mesh_output_vertices_ext = 92;
    int shaderc_limit_max_mesh_output_primitives_ext = 93;
    int shaderc_limit_max_mesh_work_group_size_x_ext = 94;
    int shaderc_limit_max_mesh_work_group_size_y_ext = 95;
    int shaderc_limit_max_mesh_work_group_size_z_ext = 96;
    int shaderc_limit_max_task_work_group_size_x_ext = 97;
    int shaderc_limit_max_task_work_group_size_y_ext = 98;
    int shaderc_limit_max_task_work_group_size_z_ext = 99;
    int shaderc_limit_max_mesh_view_count_ext = 100;
    int shaderc_limit_max_dual_source_draw_buffers_ext = 101;
    int shaderc_uniform_kind_image = 0;
    int shaderc_uniform_kind_sampler = 1;
    int shaderc_uniform_kind_texture = 2;
    int shaderc_uniform_kind_buffer = 3;
    int shaderc_uniform_kind_storage_buffer = 4;
    int shaderc_uniform_kind_unordered_access_view = 5;
    int shaderc_include_type_relative = 0;
    int shaderc_include_type_standard = 1;

    @FFMDefinition("shaderc_compiler_t shaderc_compiler_initialize()")
    MemorySegment compiler_initialize();

    @FFMDefinition("void shaderc_compiler_release(shaderc_compiler_t compiler)")
    void compiler_release(@FFMNullable MemorySegment compiler);

    @FFMDefinition("shaderc_compile_options_t shaderc_compile_options_initialize()")
    MemorySegment compile_options_initialize();

    @FFMDefinition("shaderc_compile_options_t shaderc_compile_options_clone(const shaderc_compile_options_t options)")
    MemorySegment compile_options_clone(@FFMNullable MemorySegment options);

    @FFMDefinition("void shaderc_compile_options_release(shaderc_compile_options_t options)")
    void compile_options_release(@FFMNullable MemorySegment options);

    @FFMDefinition("void shaderc_compile_options_add_macro_definition(shaderc_compile_options_t options, const char* name, size_t name_length, const char* value, size_t value_length)")
    void compile_options_add_macro_definition(@FFMNullable MemorySegment options, @FFMNullable MemorySegment name, @FFMCLong long name_length, @FFMNullable MemorySegment value, @FFMCLong long value_length);

    @FFMDefinition("void shaderc_compile_options_set_source_language(shaderc_compile_options_t options, shaderc_source_language lang)")
    void compile_options_set_source_language(@FFMNullable MemorySegment options, int lang);

    @FFMDefinition("void shaderc_compile_options_set_generate_debug_info(shaderc_compile_options_t options)")
    void compile_options_set_generate_debug_info(@FFMNullable MemorySegment options);

    @FFMDefinition("void shaderc_compile_options_set_optimization_level(shaderc_compile_options_t options, shaderc_optimization_level level)")
    void compile_options_set_optimization_level(@FFMNullable MemorySegment options, int level);

    @FFMDefinition("void shaderc_compile_options_set_forced_version_profile(shaderc_compile_options_t options, int version, shaderc_profile profile)")
    void compile_options_set_forced_version_profile(@FFMNullable MemorySegment options, int version, int profile);

    @FFMDefinition("void shaderc_compile_options_set_include_callbacks(shaderc_compile_options_t options, shaderc_include_resolve_fn resolver, shaderc_include_result_release_fn result_releaser, void* user_data)")
    void compile_options_set_include_callbacks(@FFMNullable MemorySegment options, @FFMNullable MemorySegment resolver, @FFMNullable MemorySegment result_releaser, @FFMNullable MemorySegment user_data);

    @FFMDefinition("void shaderc_compile_options_set_include_callbacks(shaderc_compile_options_t options, shaderc_include_resolve_fn resolver, shaderc_include_result_release_fn result_releaser, void* user_data)")
    void compile_options_set_include_callbacks(@Nullable Arena arena, @FFMNullable MemorySegment options, @Nullable ShadercIncludeResolveFn resolver, @Nullable ShadercIncludeResultReleaseFn result_releaser, @FFMNullable MemorySegment user_data);

    @FFMDefinition("void shaderc_compile_options_set_suppress_warnings(shaderc_compile_options_t options)")
    void compile_options_set_suppress_warnings(@FFMNullable MemorySegment options);

    @FFMDefinition("void shaderc_compile_options_set_target_env(shaderc_compile_options_t options, shaderc_target_env target, uint32_t version)")
    void compile_options_set_target_env(@FFMNullable MemorySegment options, int target, int version);

    @FFMDefinition("void shaderc_compile_options_set_target_spirv(shaderc_compile_options_t options, shaderc_spirv_version version)")
    void compile_options_set_target_spirv(@FFMNullable MemorySegment options, int version);

    @FFMDefinition("void shaderc_compile_options_set_warnings_as_errors(shaderc_compile_options_t options)")
    void compile_options_set_warnings_as_errors(@FFMNullable MemorySegment options);

    @FFMDefinition("void shaderc_compile_options_set_limit(shaderc_compile_options_t options, shaderc_limit limit, int value)")
    void compile_options_set_limit(@FFMNullable MemorySegment options, int limit, int value);

    @FFMDefinition("void shaderc_compile_options_set_auto_bind_uniforms(shaderc_compile_options_t options, bool auto_bind)")
    void compile_options_set_auto_bind_uniforms(@FFMNullable MemorySegment options, boolean auto_bind);

    @FFMDefinition("void shaderc_compile_options_set_auto_combined_image_sampler(shaderc_compile_options_t options, bool upgrade)")
    void compile_options_set_auto_combined_image_sampler(@FFMNullable MemorySegment options, boolean upgrade);

    @FFMDefinition("void shaderc_compile_options_set_hlsl_io_mapping(shaderc_compile_options_t options, bool hlsl_iomap)")
    void compile_options_set_hlsl_io_mapping(@FFMNullable MemorySegment options, boolean hlsl_iomap);

    @FFMDefinition("void shaderc_compile_options_set_hlsl_offsets(shaderc_compile_options_t options, bool hlsl_offsets)")
    void compile_options_set_hlsl_offsets(@FFMNullable MemorySegment options, boolean hlsl_offsets);

    @FFMDefinition("void shaderc_compile_options_set_binding_base(shaderc_compile_options_t options, shaderc_uniform_kind kind, uint32_t base)")
    void compile_options_set_binding_base(@FFMNullable MemorySegment options, int kind, int base);

    @FFMDefinition("void shaderc_compile_options_set_binding_base_for_stage(shaderc_compile_options_t options, shaderc_shader_kind shader_kind, shaderc_uniform_kind kind, uint32_t base)")
    void compile_options_set_binding_base_for_stage(@FFMNullable MemorySegment options, int shader_kind, int kind, int base);

    @FFMDefinition("void shaderc_compile_options_set_preserve_bindings(shaderc_compile_options_t options, bool preserve_bindings)")
    void compile_options_set_preserve_bindings(@FFMNullable MemorySegment options, boolean preserve_bindings);

    @FFMDefinition("void shaderc_compile_options_set_max_id_bound(shaderc_compile_options_t options, uint32_t max_id_bound)")
    void compile_options_set_max_id_bound(@FFMNullable MemorySegment options, int max_id_bound);

    @FFMDefinition("void shaderc_compile_options_set_auto_map_locations(shaderc_compile_options_t options, bool auto_map)")
    void compile_options_set_auto_map_locations(@FFMNullable MemorySegment options, boolean auto_map);

    @FFMDefinition("void shaderc_compile_options_set_hlsl_register_set_and_binding_for_stage(shaderc_compile_options_t options, shaderc_shader_kind shader_kind, const char* reg, const char* set, const char* binding)")
    void compile_options_set_hlsl_register_set_and_binding_for_stage(@FFMNullable MemorySegment options, int shader_kind, @FFMNullable MemorySegment reg, @FFMNullable MemorySegment set, @FFMNullable MemorySegment binding);

    @FFMDefinition("void shaderc_compile_options_set_hlsl_register_set_and_binding(shaderc_compile_options_t options, const char* reg, const char* set, const char* binding)")
    void compile_options_set_hlsl_register_set_and_binding(@FFMNullable MemorySegment options, @FFMNullable MemorySegment reg, @FFMNullable MemorySegment set, @FFMNullable MemorySegment binding);

    @FFMDefinition("void shaderc_compile_options_set_hlsl_functionality1(shaderc_compile_options_t options, bool enable)")
    void compile_options_set_hlsl_functionality1(@FFMNullable MemorySegment options, boolean enable);

    @FFMDefinition("void shaderc_compile_options_set_hlsl_16bit_types(shaderc_compile_options_t options, bool enable)")
    void compile_options_set_hlsl_16bit_types(@FFMNullable MemorySegment options, boolean enable);

    @FFMDefinition("void shaderc_compile_options_set_vulkan_rules_relaxed(shaderc_compile_options_t options, bool enable)")
    void compile_options_set_vulkan_rules_relaxed(@FFMNullable MemorySegment options, boolean enable);

    @FFMDefinition("void shaderc_compile_options_set_invert_y(shaderc_compile_options_t options, bool enable)")
    void compile_options_set_invert_y(@FFMNullable MemorySegment options, boolean enable);

    @FFMDefinition("void shaderc_compile_options_set_nan_clamp(shaderc_compile_options_t options, bool enable)")
    void compile_options_set_nan_clamp(@FFMNullable MemorySegment options, boolean enable);

    @FFMDefinition("shaderc_compilation_result_t shaderc_compile_into_spv(const shaderc_compiler_t compiler, const char* source_text, size_t source_text_size, shaderc_shader_kind shader_kind, const char* input_file_name, const char* entry_point_name, const shaderc_compile_options_t additional_options)")
    MemorySegment compile_into_spv(@FFMNullable MemorySegment compiler, @FFMNullable MemorySegment source_text, @FFMCLong long source_text_size, int shader_kind, @FFMNullable MemorySegment input_file_name, @FFMNullable MemorySegment entry_point_name, @FFMNullable MemorySegment additional_options);

    @FFMDefinition("shaderc_compilation_result_t shaderc_compile_into_spv_assembly(const shaderc_compiler_t compiler, const char* source_text, size_t source_text_size, shaderc_shader_kind shader_kind, const char* input_file_name, const char* entry_point_name, const shaderc_compile_options_t additional_options)")
    MemorySegment compile_into_spv_assembly(@FFMNullable MemorySegment compiler, @FFMNullable MemorySegment source_text, @FFMCLong long source_text_size, int shader_kind, @FFMNullable MemorySegment input_file_name, @FFMNullable MemorySegment entry_point_name, @FFMNullable MemorySegment additional_options);

    @FFMDefinition("shaderc_compilation_result_t shaderc_compile_into_preprocessed_text(const shaderc_compiler_t compiler, const char* source_text, size_t source_text_size, shaderc_shader_kind shader_kind, const char* input_file_name, const char* entry_point_name, const shaderc_compile_options_t additional_options)")
    MemorySegment compile_into_preprocessed_text(@FFMNullable MemorySegment compiler, @FFMNullable MemorySegment source_text, @FFMCLong long source_text_size, int shader_kind, @FFMNullable MemorySegment input_file_name, @FFMNullable MemorySegment entry_point_name, @FFMNullable MemorySegment additional_options);

    @FFMDefinition("shaderc_compilation_result_t shaderc_assemble_into_spv(const shaderc_compiler_t compiler, const char* source_assembly, size_t source_assembly_size, const shaderc_compile_options_t additional_options)")
    MemorySegment assemble_into_spv(@FFMNullable MemorySegment compiler, @FFMNullable MemorySegment source_assembly, @FFMCLong long source_assembly_size, @FFMNullable MemorySegment additional_options);

    @FFMDefinition("void shaderc_result_release(shaderc_compilation_result_t result)")
    void result_release(@FFMNullable MemorySegment result);

    @FFMDefinition("size_t shaderc_result_get_length(const shaderc_compilation_result_t result)")
    @FFMCLong long result_get_length(@FFMNullable MemorySegment result);

    @FFMDefinition("size_t shaderc_result_get_num_warnings(const shaderc_compilation_result_t result)")
    @FFMCLong long result_get_num_warnings(@FFMNullable MemorySegment result);

    @FFMDefinition("size_t shaderc_result_get_num_errors(const shaderc_compilation_result_t result)")
    @FFMCLong long result_get_num_errors(@FFMNullable MemorySegment result);

    @FFMDefinition("shaderc_compilation_status shaderc_result_get_compilation_status(const shaderc_compilation_result_t result)")
    int result_get_compilation_status(@FFMNullable MemorySegment result);

    @FFMDefinition("const char* shaderc_result_get_bytes(const shaderc_compilation_result_t result)")
    MemorySegment result_get_bytes(@FFMNullable MemorySegment result);

    @FFMDefinition("const char* shaderc_result_get_error_message(const shaderc_compilation_result_t result)")
    MemorySegment result_get_error_message(@FFMNullable MemorySegment result);

    @FFMDefinition("void shaderc_get_spv_version(unsigned int* version, unsigned int* revision)")
    void get_spv_version(@FFMNullable MemorySegment version, @FFMNullable MemorySegment revision);

    @FFMDefinition("bool shaderc_parse_version_profile(const char* str, int* version, shaderc_profile* profile)")
    boolean parse_version_profile(@FFMNullable MemorySegment str, @FFMNullable MemorySegment version, @FFMNullable MemorySegment profile);


    static Shaderc create(SymbolLookup lookup) {
        ShadercLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(Shaderc.class, cfg);
    }

    static Shaderc load() {
        return create(ShadercLibrary.lookup());
    }

}
