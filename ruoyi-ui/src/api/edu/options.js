import request from '@/utils/request'

// 查询学院选项
export function listCollegeOptions() {
  return request({
    url: '/edu/options/colleges',
    method: 'get'
  })
}

// 查询专业选项
export function listMajorOptions(collegeId) {
  return request({
    url: '/edu/options/majors',
    method: 'get',
    params: { collegeId }
  })
}

// 查询班级选项
export function listClassOptions(majorId) {
  return request({
    url: '/edu/options/classes',
    method: 'get',
    params: { majorId }
  })
}

// 查询教师选项
export function listTeacherOptions(collegeId) {
  return request({
    url: '/edu/options/teachers',
    method: 'get',
    params: { collegeId }
  })
}
