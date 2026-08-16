import request from '@/utils/request'

// 查询药物信息列表
export function listMedicine(query) {
  return request({
    url: '/medicine/medicine/list',
    method: 'get',
    params: query
  })
}

// 查询药物信息详细
export function getMedicine(id) {
  return request({
    url: '/medicine/medicine/' + id,
    method: 'get'
  })
}

// 新增药物信息
export function addMedicine(data) {
  return request({
    url: '/medicine/medicine',
    method: 'post',
    data: data
  })
}

// 修改药物信息
export function updateMedicine(data) {
  return request({
    url: '/medicine/medicine',
    method: 'put',
    data: data
  })
}

// 删除药物信息
export function delMedicine(id) {
  return request({
    url: '/medicine/medicine/' + id,
    method: 'delete'
  })
}
